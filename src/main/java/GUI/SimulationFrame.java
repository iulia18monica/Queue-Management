package GUI;

import javax.swing.*;
import java.awt.*;

public class SimulationFrame extends JFrame {
    public JTextField txtClients = new JTextField(5);
    public JTextField txtQueues = new JTextField(5);
    public JTextField txtArrivalMin = new JTextField(5);
    public JTextField txtArrivalMax = new JTextField(5);
    public JTextField txtServiceMin = new JTextField(5);
    public JTextField txtServiceMax = new JTextField(5);
    public JTextField txtSimTime = new JTextField(5);
    public JButton startBtn = new JButton("Start simulare");
    public JButton case1Btn = new JButton("Caz 1");
    public JButton case2Btn = new JButton("Caz 2");
    public JButton case3Btn = new JButton("Caz 3");
    public JTextArea logArea = new JTextArea();
    private static JLabel timerLabel = new JLabel("Timp: 0");

    public SimulationFrame() {
        setTitle("Simulare Cozi - TP");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setVisible(true);

        Color visiniu = new Color(139, 0, 0);
        Color mov = new Color(128, 0, 128);
        Color verde = new Color(0, 128, 0);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setPreferredSize(new Dimension(300, getHeight()));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 3, true), // Bordură neagră
                "Date introducere"));

        inputPanel.add(createField("Număr clienți:", txtClients, Color.BLACK));
        inputPanel.add(createField("Număr cozi:", txtQueues, Color.BLACK));
        inputPanel.add(createField("Timp sosire minim:", txtArrivalMin, Color.BLUE));
        inputPanel.add(createField("Timp sosire maxim:", txtArrivalMax, Color.BLUE));
        inputPanel.add(createField("Timp servire minim:", txtServiceMin, verde));
        inputPanel.add(createField("Timp servire maxim:", txtServiceMax, verde));
        inputPanel.add(createField("Durată simulare:", txtSimTime, mov));

        case1Btn.setBackground(Color.GRAY);
        case1Btn.setForeground(Color.BLACK);
        case2Btn.setBackground(Color.GRAY);
        case2Btn.setForeground(Color.BLACK);
        case3Btn.setBackground(Color.GRAY);
        case3Btn.setForeground(Color.BLACK);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 5, 5));
        buttonPanel.add(case1Btn);
        buttonPanel.add(case2Btn);
        buttonPanel.add(case3Btn);
        inputPanel.add(buttonPanel);

        startBtn.setBackground(Color.GRAY);
        startBtn.setForeground(Color.BLACK);

        JPanel startPanel = new JPanel();
        startPanel.add(startBtn);
        inputPanel.add(startPanel);

        add(inputPanel, BorderLayout.WEST);

        JPanel simPanel = new JPanel(new BorderLayout(5, 5));
        simPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 3, true),
                "Simulare în timp real"));

        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.BLACK);

        JPanel topSimPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topSimPanel.add(timerLabel);
        simPanel.add(topSimPanel, BorderLayout.NORTH);

        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        logArea.setEditable(false);
        logArea.setBackground(Color.WHITE);

        JScrollPane logScrollPane = new JScrollPane(logArea);
        simPanel.add(logScrollPane, BorderLayout.CENTER);

        JScrollPane simScrollPane = new JScrollPane(simPanel);
        add(simScrollPane, BorderLayout.CENTER);
    }

    private JPanel createField(String labelText, JTextField field, Color color) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel label = new JLabel(labelText);
        label.setForeground(color);
        label.setPreferredSize(new Dimension(150, 25));
        field.setMaximumSize(new Dimension(120, 25));
        panel.add(label);
        panel.add(field);
        return panel;
    }

    public void appendLog(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public void showAverage(double avg) {
        JOptionPane.showMessageDialog(this,
                "Timp mediu de așteptare: " + String.format("%.2f", avg) + " secunde",
                "Rezultat simulare",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void setTimer(int currentTime) {
        timerLabel.setText("Timp: " + currentTime + " s");
    }
}
