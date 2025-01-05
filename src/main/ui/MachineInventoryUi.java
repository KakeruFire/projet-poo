package ui;

import Sprite.Machine;
import javax.swing.*;
import java.awt.*;

public class MachineInventoryUi extends JPanel {
    private Machine machine;

    public MachineInventoryUi(Machine machine) {
        this.machine = machine;
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(300, 400));
        setBackground(Color.LIGHT_GRAY);

        JLabel titleLabel = new JLabel("Inventaire de la machine : " + machine.getType());
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        JList<String> inventoryList = new JList<>(machine.getInv().stream()
                .map(resource -> resource.getClass().getSimpleName())
                .toArray(String[]::new));
        add(new JScrollPane(inventoryList), BorderLayout.CENTER);

        JButton closeButton = new JButton("Fermer");
        closeButton.addActionListener(e -> closeInventory());
        add(closeButton, BorderLayout.SOUTH);
    }

    private void closeInventory() {
        SwingUtilities.getWindowAncestor(this).dispose();
    }

    public Machine getMachine(){
        return machine ;
    }
}
