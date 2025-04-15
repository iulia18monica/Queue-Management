package business.logic;

import model.Casa;
import model.Client;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Simulation implements Runnable {
    private final int maxSimulationTime;
    public final List<Client> clients;
    public final Scheduler scheduler;
    public final List<Casa> cozi;
    private int currentTime = 0;
    private int[] clientsInQueuesPerSecond;
    private int peakHour = 0;
    private int maxClientsInQueues = 0;
    private static Simulation currentInstance;
    private double totalServiceTime = 0;
    private int totalClientsServed = 0;

    public Simulation(int maxTime, List<Client> clients, List<Casa> cozi) {
        this.maxSimulationTime = maxTime;
        this.clients = new ArrayList<>(clients);
        this.cozi = cozi;
        this.scheduler = new Scheduler(cozi);
        currentInstance = this;
    }

    public static int getCurrentTime() {
        return currentInstance.currentTime;
    }

    public static void updateGUI() {
        GUI.GUI.updateState(currentInstance.currentTime, currentInstance.clients, currentInstance.cozi);
    }

    @Override
    public void run() {
        ExecutorService executor = Executors.newFixedThreadPool(cozi.size());
        for (Casa casa : cozi) {
            executor.execute(casa);
        }

        clientsInQueuesPerSecond = new int[maxSimulationTime + 1];
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("istoric_simulari.txt", true))) {
            writer.write("=== Simulare începută la " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) +
                    " ===\n\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        while (currentTime <= maxSimulationTime) {
            int finalTime = currentTime;
            List<Client> arrived = clients.stream()
                    .filter(c -> c.getArrivalTime() == finalTime)
                    .collect(Collectors.toList());

            for (Client c : arrived) {
                totalServiceTime += c.getServiceTime();
                totalClientsServed++;
                scheduler.dispatchClient(c);
            }

            clients.removeAll(arrived);
            updateGUI();

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("istoric_simulari.txt", true))) {
                writer.write("Timp " + currentTime + ":\n");

                int idx = 1;
                for (Casa casa : cozi) {
                    String status = casa.getClientQueueStatus();
                    writer.write("  Coada " + idx + ": ");
                    if (status.equals("[]")) {
                        writer.write("inchisa\n");
                    } else {
                        writer.write(status + "\n");
                    }
                    idx++;
                }

                writer.write("  Clienți care nu au ajuns: ");
                if (clients.isEmpty()) {
                    writer.write("niciunul\n");
                } else {
                    for (Client c : clients) {
                        writer.write(c.toString() + " ");
                    }
                    writer.write("\n");
                }

                writer.write("\n");
            } catch (IOException e) {
                e.printStackTrace();
            }

            int totalClientsInQueues = 0;
            for (Casa casa : cozi) {
                if (casa.getTotalServiceTime() > 0) {
                    totalClientsInQueues++;
                }
            }

            clientsInQueuesPerSecond[currentTime] = totalClientsInQueues;

            if (totalClientsInQueues > maxClientsInQueues) {
                maxClientsInQueues = totalClientsInQueues;
                peakHour = currentTime;
            }

            if (clients.isEmpty() && totalClientsInQueues == 0) {
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            currentTime++;
        }

        for (Casa casa : cozi) {
            casa.stop();
        }
        executor.shutdown();

        double totalWait = 0;
        for (Casa casa : cozi) {
            totalWait += casa.getAverageWaitingTime() * casa.clientsServed;
        }

        double averageWait = (totalClientsServed == 0) ? 0 : totalWait / totalClientsServed;
        double averageService = (totalClientsServed == 0) ? 0 : totalServiceTime / totalClientsServed;

        GUI.GUI.showFinalStats(averageWait, averageService, peakHour);
    }
}
