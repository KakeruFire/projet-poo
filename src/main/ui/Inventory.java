package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Sprite.Machine;
import Sprite.Resource;

/**
 * La classe Inventory gère l'affichage des ressources possédées par le joueur
 * ainsi que le bouton pour ouvrir/fermer l'inventaire.
 */
public class Inventory extends JPanel {
    private Resource selectedResource; // Ressource actuellement sélectionnée
    private JFrame inventoryFrame; // Fenêtre pour afficher l'inventaire
    private ArrayList<Resource> resources; // Liste des ressources dans l'inventaire
    private Map<String, Integer> machines; // Map des machines par type et quantité
    private List<Machine> machineList; // Liste des machines
    private int capacity; // Capacité maximale de l'inventaire
    private JScrollPane scrollPane; // Panneau de défilement pour les contenus
    private JPanel contentPanel; // Panel pour afficher le contenu
    private static BufferedImage inventoryImage = ResourceLoader.loadImage("buttons/inventory.png");
    private Button invBtn; // Bouton pour ouvrir/fermer l'inventaire

    /**
     * Constructeur de la classe Inventory.
     */
    public Inventory() {
        resources = new ArrayList<>();
        machines = new HashMap<>();
        machineList = new ArrayList<>();
        capacity = 10;

        // Initialisation du JFrame pour l'inventaire
        inventoryFrame = new JFrame("Inventaire");
        inventoryFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        inventoryFrame.setSize(800, 600);
        inventoryFrame.add(this); // Ajoute ce JPanel à la fenêtre
        inventoryFrame.setLocationRelativeTo(null); // Centre la fenêtre à l'écran

        // Configuration de base du JPanel
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // Création du panneau de contenu
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBackground(new Color(50, 50, 50));

        // Panneau de défilement pour contenir les ressources et les machines
        scrollPane = new JScrollPane(contentPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Initialisation du bouton dans Inventory
        invBtn = new Button(inventoryImage, 1450, -12, 65, 70, "");

        add(scrollPane, BorderLayout.CENTER);
        renderContent();
    }

    public ArrayList<Resource> getResources() {
        return resources;
    }

    public Button getInvBtn() {
        return invBtn;
    }

    public boolean isFull() {
        return resources.size() >= capacity;
    }

    /**
     * Ajoute une ressource à l'inventaire.
     * 
     * @param resource La ressource à ajouter.
     */
    public void addResource(Resource resource) {
        for (Resource res : resources) {
            if (res.getName().equals(resource.getName())) {
                res.increaseNumber(1);
                renderContent();
                return;
            }
        }
        resources.add(resource);
        renderContent();
    }

    /**
     * Ajoute une machine à l'inventaire.
     * 
     * @param machine La machine à ajouter.
     */
    public void addMachine(Machine machine) {
        if (machine != null) {
            String machineType = machine.getClass().getSimpleName();
            machines.put(machineType, machines.getOrDefault(machineType, 0) + 1);
            machineList.add(machine);
            renderContent();
        }
    }

    /**
     * Met à jour le contenu affiché dans le panneau.
     */
    public void renderContent() {
        contentPanel.removeAll();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Affichage des ressources
        for (Resource resource : resources) {
            JPanel resourcePanel = createResourcePanel(resource);
            contentPanel.add(resourcePanel, gbc);
            gbc.gridx++;
            if (gbc.gridx >= 4) { // 4 colonnes maximum
                gbc.gridx = 0;
                gbc.gridy++;
            }
        }

        // Affichage des machines
        gbc.gridx = 0;
        gbc.gridy++;
        for (Machine machine : machineList) {
            JPanel machinePanel = createMachinePanel(machine);
            contentPanel.add(machinePanel, gbc);
            gbc.gridx++;
            if (gbc.gridx >= 4) { // 4 colonnes maximum
                gbc.gridx = 0;
                gbc.gridy++;
            }
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Crée un panneau Swing pour une ressource.
     * 
     * @param resource La ressource à afficher.
     * @return Un JPanel représentant la ressource.
     */
    private JPanel createResourcePanel(Resource resource) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(100, 120));
        panel.setBackground(new Color(70, 70, 70));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel imageLabel = new JLabel(new ImageIcon(resource.getImage()));
        JLabel quantityLabel = new JLabel("Quantité: " + resource.getNumber(), JLabel.CENTER);
        quantityLabel.setForeground(Color.WHITE);
        JLabel nameLabel = new JLabel(resource.getName(), JLabel.CENTER);
        nameLabel.setForeground(Color.WHITE);

        panel.add(quantityLabel, BorderLayout.NORTH); // Quantité au-dessus de l'icône
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(nameLabel, BorderLayout.SOUTH);
        return panel;
    }

    /**
     * Crée un panneau Swing pour une machine.
     * 
     * @param machine La machine à afficher.
     * @return Un JPanel représentant la machine.
     */
    private JPanel createMachinePanel(Machine machine) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(100, 120));
        panel.setBackground(new Color(70, 70, 70));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel imageLabel = new JLabel(new ImageIcon(machine.getImage()));
        JLabel typeLabel = new JLabel(machine.getClass().getSimpleName(), JLabel.CENTER);
        typeLabel.setForeground(Color.WHITE);
        JLabel quantityLabel = new JLabel("Quantité: " + machines.getOrDefault(machine.getClass().getSimpleName(), 0), JLabel.CENTER);
        quantityLabel.setForeground(Color.WHITE);

        panel.add(quantityLabel, BorderLayout.NORTH); // Quantité au-dessus de l'icône
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(typeLabel, BorderLayout.SOUTH);
        return panel;
    }

    /**
     * Ouvre ou ferme l'inventaire.
     */
    public void toggleVisibility() {
        if (inventoryFrame.isVisible()) {
            inventoryFrame.setVisible(false);
        } else {
            renderContent(); // Mise à jour du contenu avant d'ouvrir
            inventoryFrame.setVisible(true);
        }
    }
}
