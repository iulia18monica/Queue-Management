package GUI;

import business.logic.Generator;
import business.logic.Simulation;
import model.Casa;
import model.Client;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class GUI {
    private static SimulationFrame frame;
    private static Thread simThread;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            frame = new SimulationFrame();

            frame.startBtn.addActionListener(e -> startSimulationFromInput());
            frame.case1Btn.addActionListener(e -> setPresetCase(1));
            frame.case2Btn.addActionListener(e -> setPresetCase(2));
            frame.case3Btn.addActionListener(e -> setPresetCase(3));
        });
    }

    private static void setPresetCase(int caseNumber) {
        switch (caseNumber) {
            case 1 -> {
                frame.txtClients.setText("4");
                frame.txtQueues.setText("2");
                frame.txtArrivalMin.setText("2");
                frame.txtArrivalMax.setText("30");
                frame.txtServiceMin.setText("2");
                frame.txtServiceMax.setText("4");
                frame.txtSimTime.setText("60");
            }
            case 2 -> {
                frame.txtClients.setText("50");
                frame.txtQueues.setText("5");
                frame.txtArrivalMin.setText("2");
                frame.txtArrivalMax.setText("40");
                frame.txtServiceMin.setText("1");
                frame.txtServiceMax.setText("7");
                frame.txtSimTime.setText("60");
            }
            case 3 -> {
                frame.txtClients.setText("1000");
                frame.txtQueues.setText("20");
                frame.txtArrivalMin.setText("10");
                frame.txtArrivalMax.setText("100");
                frame.txtServiceMin.setText("3");
                frame.txtServiceMax.setText("9");
                frame.txtSimTime.setText("200");
            }
        }
    }

    private static void startSimulationFromInput() {
        int clients = Integer.parseInt(frame.txtClients.getText());
        int queues = Integer.parseInt(frame.txtQueues.getText());
        int aMin = Integer.parseInt(frame.txtArrivalMin.getText());
        int aMax = Integer.parseInt(frame.txtArrivalMax.getText());
        int sMin = Integer.parseInt(frame.txtServiceMin.getText());
        int sMax = Integer.parseInt(frame.txtServiceMax.getText());
        int simTime = Integer.parseInt(frame.txtSimTime.getText());

        List<Client> generatedClients = Generator.generateClients(clients, aMin, aMax, sMin, sMax);
        List<Casa> cozi = new ArrayList<>();
        for (int i = 0; i < queues; i++) {
            cozi.add(new Casa(i + 1));
        }

        Simulation simulation = new Simulation(simTime, generatedClients, cozi);
        simThread = new Thread(simulation);
        simThread.start();
    }

    public static void updateState(int currentTime, List<Client> remainingClients, List<Casa> cozi) {
        SwingUtilities.invokeLater(() -> {
            frame.setTimer(currentTime);
            frame.logArea.setText("");

            frame.appendLog("Waiting Clients:");
            for (Client c : remainingClients) {
                frame.appendLog(c.toString());
            }

            for (Casa casa : cozi) {
                frame.appendLog("Queue " + casa.getId() + ": " + casa.getClientQueueStatus());
            }
        });
    }

    public static void showFinalStats(double avgWaitingTime, double avgServiceTime, int peakHour) {
        SwingUtilities.invokeLater(() -> {
            String message = String.format("""
                Timp mediu de așteptare: %.2f secunde
                Timp mediu de servire: %.2f secunde
                Peak Hour (vârf clienți): secunda %d
            """, avgWaitingTime, avgServiceTime, peakHour);

            JOptionPane.showMessageDialog(frame, message, "Rezultate simulare", JOptionPane.INFORMATION_MESSAGE);
        });
    }
}
