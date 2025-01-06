package ui;

import Sprite.Machine;
import Sprite.Resource;

import javax.swing.*;
import java.awt.*;
import java.util.List;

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

        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));

        List<Resource> resources = machine.getInv();
        for (Resource resource : resources) {
            JPanel resourcePanel = new JPanel(new BorderLayout());
            resourcePanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            resourcePanel.setBackground(Color.WHITE);

            JLabel resourceLabel = new JLabel(resource.getClass().getSimpleName());
            resourcePanel.add(resourceLabel, BorderLayout.CENTER);

            JButton transferButton = new JButton("Ajouter à l'inventaire");
            transferButton.addActionListener(e -> transferResource(resource));
            resourcePanel.add(transferButton, BorderLayout.EAST);

            inventoryPanel.add(resourcePanel);
        }

        JScrollPane scrollPane = new JScrollPane(inventoryPanel);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Fermer");
        closeButton.addActionListener(e -> closeInventory());
        add(closeButton, BorderLayout.SOUTH);
    }

    private void transferResource(Resource resource) {
        // Ajouter la ressource à l'inventaire principal
        boolean success = machine.transferToMainInventory(resource);
        if (success) {
            JOptionPane.showMessageDialog(this, "Ressource ajoutée à l'inventaire principal.");
            refreshUi();
        } else {
            JOptionPane.showMessageDialog(this, "Impossible de transférer la ressource.");
        }
    }

    private void refreshUi() {
        // Actualise l'interface utilisateur pour refléter les modifications dans l'inventaire
        removeAll();
        revalidate();
        repaint();
        new MachineInventoryUi(machine); // Recharge la nouvelle version
    }

    private void closeInventory() {
        SwingUtilities.getWindowAncestor(this).dispose();
    }

    public Machine getMachine() {
        return machine;
    }
}
