package ecotextilesim;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
public class Mytext extends JFrame {

    public static List<Machineusage> machineUsageList = new ArrayList<>();


    public Mytext() {
        super("Textile Machine Resource Input");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Add Machine & Resource Data", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        JTextField machineNameField = new JTextField();
        machineNameField.setMaximumSize(new Dimension(600, 30));

        String[] machines = {
                "Blow Room Machine", "Carding Machine", "Ring Spinning Machine",
                "Dyeing Machine", "Stenter Machine", "Loom Machine"
        };

        JComboBox<String> machineDropdown = new JComboBox<>(machines);
        machineDropdown.setMaximumSize(new Dimension(600, 30));

        JButton addButton = new JButton("Add Machine");
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton showAllButton = new JButton("Show All Machines");
        showAllButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton exportPDFButton = new JButton("Export PDF Report");
        exportPDFButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        exportPDFButton.setBackground(new Color(33, 150, 243));
        exportPDFButton.setForeground(Color.WHITE);
        exportPDFButton.setFocusPainted(false);
        exportPDFButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        exportPDFButton.addActionListener(e -> {

            PDFExporter.exportReport(machineUsageList, "EcoTextile_Report.pdf");
            JOptionPane.showMessageDialog(this, "PDF Exported Successfully.");
        });
        centerPanel.add(machineNameField);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(machineDropdown);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(addButton);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(showAllButton);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(exportPDFButton);

        add(centerPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            String name = machineNameField.getText().trim();
            String type = (String) machineDropdown.getSelectedItem();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a machine name.");
                return;
            }


            new Machineinputpanel(name, type);
        });

        showAllButton.addActionListener(e -> {
            if (machineUsageList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No machines added yet.");
                return;
            }

            StringBuilder summary = new StringBuilder();
            for (Machineusage m : machineUsageList) {
                summary.append("Name: ").append(m.getMachineName()).append("\n");
                summary.append("Type: ").append(m.getMachineType()).append("\n");
                summary.append("Energy: ").append(m.getEnergyUsed()).append(" kWh\n");
                summary.append("Water: ").append(m.getWaterUsed()).append(" L\n");
                summary.append("Dye: ").append(m.getDyeUsed()).append(" g\n");
                summary.append("---\n");
            }

            JTextArea textArea = new JTextArea(summary.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
            JScrollPane scrollPane = new JScrollPane(textArea);

            JOptionPane.showMessageDialog(this, scrollPane, "All Machine Data", JOptionPane.INFORMATION_MESSAGE);
        });
        setVisible(true);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(Mytext::new);
    }
}

