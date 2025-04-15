package model;

import business.logic.Simulation;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Casa implements Runnable {
    private final int id;
    private final BlockingQueue<Client> clienti = new LinkedBlockingQueue<>();
    private boolean running = true;
    private int totalWaitingTime = 0;
    public int clientsServed = 0;

    public Casa(int id) {
        this.id = id;
    }

    public synchronized void addClient(Client client) {
        clienti.add(client);
    }

    public String getClientQueueStatus() {
        return clienti.toString();
    }

    public synchronized void stop() {
        running = false;
    }

    public double getAverageWaitingTime() {
        return clientsServed == 0 ? 0 : (double) totalWaitingTime / clientsServed;
    }

    @Override
    public void run() {
        while (running || !clienti.isEmpty()) {
            try {
                Client client = clienti.peek();

                if (client != null) {
                    int waitingTime = Simulation.getCurrentTime() - client.getArrivalTime();
                    client.setWaitingTime(waitingTime);
                    totalWaitingTime += waitingTime;
                    clientsServed++;
                    while (client.getRemainingServiceTime() > 0) {
                        Thread.sleep(1000);
                        client.setRemainingServiceTime(client.getRemainingServiceTime() - 1);
                        Simulation.updateGUI();
                    }

                    clienti.poll();
                } else {
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public int getId() {
        return id;
    }

    public synchronized int getTotalServiceTime() {
        int total = 0;
        for (Client c : clienti) {
            total += c.getRemainingServiceTime();
        }
        return total;
    }

}
