package ui;


    import javax.swing.*;

import Sprite.Resource;

import java.awt.*;
import java.util.ArrayList;
import Sprite.Collector;

public class MachineSettingsUi extends JPanel {
    private Collector collector;
    private JComboBox<String> resourceComboBox;
    private JButton confirmButton;

    public MachineSettingsUi(Collector collector, ArrayList<Resource> adjacentResources) {
        this.collector = collector;

        // Configuration du panneau
        setLayout(new BorderLayout());
        setBackground(new Color(50, 50, 50));
        setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));

        // Titre
        JLabel title = new JLabel("Réglages de la Récolteuse");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // Liste des ressources
        JPanel resourcePanel = new JPanel();
        resourcePanel.setBackground(new Color(50, 50, 50));
        resourcePanel.setLayout(new BoxLayout(resourcePanel, BoxLayout.Y_AXIS));

        resourcePanel.add(new JLabel("Sélectionnez une ressource :"));
        resourceComboBox = new JComboBox<>();
        for (Resource resource : adjacentResources) {
            resourceComboBox.addItem(resource.getName());
        }
        resourcePanel.add(resourceComboBox);
        add(resourcePanel, BorderLayout.CENTER);

        // Bouton de confirmation
        confirmButton = new JButton("Confirmer");
        confirmButton.addActionListener(e -> {
            String selectedResourceName = (String) resourceComboBox.getSelectedItem();
            for (Resource resource : adjacentResources) {
                if (resource.getName().equals(selectedResourceName)) {
                    collector.setSelectedResource(resource);
                    System.out.println("Ressource sélectionnée : " + selectedResourceName);
                    // Fermer ou cacher le panneau après la confirmation
                    SwingUtilities.getWindowAncestor(this).dispose();
                    break;
                }
            }
        });
        add(confirmButton, BorderLayout.SOUTH);
    }

    
}
