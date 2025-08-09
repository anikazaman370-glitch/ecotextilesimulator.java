package ecotextilesim;
import javax.swing.*;
import java.awt.GridLayout;

public class Machineinputpanel extends JDialog {
    public Machineinputpanel(String machineName, String machineType) {
        setTitle("Machine Input Panel");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setModal(true);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField energyField = new JTextField();
        JTextField waterField = new JTextField();
        JTextField dyeField = new JTextField();

        panel.add(new JLabel("Energy Used (kWh):"));
        panel.add(energyField);
        panel.add(new JLabel("Water Used (L):"));
        panel.add(waterField);
        panel.add(new JLabel("Synthetic Dye Used (g):"));
        panel.add(dyeField);

        JButton submit = new JButton("Add Machine Data");
        submit.addActionListener(e -> {
            int energy = Integer.parseInt(energyField.getText());
            int water = Integer.parseInt(waterField.getText());
            int dye = Integer.parseInt(dyeField.getText());

            Mytext.machineUsageList.add(new Machineusage(machineName, machineType, energy, water, dye));
            dispose();
        });

        panel.add(submit);
        add(panel);
        setVisible(true);
    }
}

