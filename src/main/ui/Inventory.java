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
 * La classe Inventory gère l'affichage des ressources et des machines
 * possédées par le joueur dans un jeu. Elle fournit également une interface
 * utilisateur pour interagir avec ces éléments.
 * 
 * @version 1.2
 */
public class Inventory extends JPanel {
    private JFrame inventoryFrame; // Fenêtre pour afficher l'inventaire
    private ArrayList<Resource> resources; // Liste des ressources dans l'inventaire
    private Map<String, Integer> machines; // Map des machines par type et quantité
    private List<Machine> machineList; // Liste des machines
    private List<JPanel> resourcePanels; // Panneaux réutilisables pour les ressources
    private List<JPanel> machinePanels; // Panneaux réutilisables pour les machines
    private int capacity; // Capacité maximale de l'inventaire
    private JScrollPane scrollPane; // Panneau de défilement pour les contenus
    private JPanel contentPanel; // Panel pour afficher le contenu
    private static BufferedImage inventoryImage = ResourceLoader.loadImage("buttons/inventory.png");
    private Button invBtn; // Bouton pour ouvrir/fermer l'inventaire
    private boolean needsUpdate; // Indique si une mise à jour est nécessaire

    /**
     * Constructeur de la classe Inventory.
     */
    public Inventory() {
        resources = new ArrayList<>();
        machines = new HashMap<>();
        machineList = new ArrayList<>();
        resourcePanels = new ArrayList<>();
        machinePanels = new ArrayList<>();
        capacity = 10;
        needsUpdate = false;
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

    /**
     * Retourne la liste des ressources dans l'inventaire.
     *
     * @return une liste des ressources disponibles.
     */
    public ArrayList<Resource> getResources() {
        return resources;
    }

    /**
     * Retourne le bouton d'ouverture ou de fermeture de l'inventaire.
     *
     * @return l'objet Button associé.
     */
    public Button getInvBtn() {
        return invBtn;
    }

    /**
     * Retourne la liste des machines dans l'inventaire.
     *
     * @return une liste des machines disponibles.
     */
    public List<Machine> getMachines() {
        return machineList;
    }

    /**
     * Met à jour la liste des ressources présentes dans l'inventaire.
     *
     * @param resources une nouvelle liste de ressources.
     */
    public void setResources(ArrayList<Resource> resources) {
        this.resources = resources;
    }

    /**
     * Vérifie si l'inventaire a atteint sa capacité maximale.
     *
     * @return true si l'inventaire est plein, false sinon.
     */
    public boolean isFull() {
        return resources.size() >= capacity;
    }

    /**
     * Retourne une machine spécifique en fonction de son type.
     *
     * @param machineType le type de la machine à rechercher.
     * @return une machine correspondante ou null si elle n'existe pas.
     */
    public Machine getMachineByType(String machineType) {
        for (Machine machine : machineList) {
            if (machine.getType().equals(machineType)) {
                return machine;
            }
        }
        return null; // Retourne null si aucune machine n'a le type spécifié.
    }

    /**
     * Ajoute une ressource à l'inventaire. Si la ressource existe déjà,
     * la quantité est augmentée. Sinon, la ressource est ajoutée.
     *
     * @param resource la ressource à ajouter.
     */
    public void addResource(Resource resource) {
        resource.initializeResizedImage(80, 80); // Redimensionne une fois à 80x80
        for (Resource res : resources) {
            if (res.getName().equals(resource.getName())) {
                res.increaseNumber(1);
                markNeedsUpdate();
                return;
            }
        }
        resources.add(resource);
        markNeedsUpdate();
    }

    /**
     * Ajoute une machine à l'inventaire. Si le type de machine existe déjà,
     * la quantité est augmentée.
     *
     * @param machine la machine à ajouter.
     */
    public void addMachine(Machine machine) {
        if (machine != null) {
            String machineType = machine.getClass().getSimpleName();
            machines.put(machineType, machines.getOrDefault(machineType, 0) + 1);
            machineList.add(machine);
            markNeedsUpdate();
        }
    }

    /**
     * Met à jour l'interface utilisateur de l'inventaire. Les panneaux sont
     * recréés ou mis à jour en fonction des ressources et des machines actuelles.
     */
    public void renderContent() {
        if (!needsUpdate) {
            return;
        }
        needsUpdate = false;

        contentPanel.removeAll();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Affichage des ressources
        int panelIndex = 0;
        for (Resource resource : resources) {
            JPanel panel;
            if (panelIndex < resourcePanels.size()) {
                panel = resourcePanels.get(panelIndex);
                updateResourcePanel(panel, resource);
            } else {
                panel = createResourcePanel(resource);
                resourcePanels.add(panel);
            }
            contentPanel.add(panel, gbc);
            gbc.gridx++;
            if (gbc.gridx >= 4) {
                gbc.gridx = 0;
                gbc.gridy++;
            }
            panelIndex++;
        }

        // Affichage des machines
        gbc.gridx = 0;
        gbc.gridy++;
        panelIndex = 0;
        for (Machine machine : machineList) {
            JPanel panel;
            if (panelIndex < machinePanels.size()) {
                panel = machinePanels.get(panelIndex);
                updateMachinePanel(panel, machine);
            } else {
                panel = createMachinePanel(machine);
                machinePanels.add(panel);
            }
            contentPanel.add(panel, gbc);
            gbc.gridx++;
            if (gbc.gridx >= 4) {
                gbc.gridx = 0;
                gbc.gridy++;
            }
            panelIndex++;
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Crée un panneau graphique pour une ressource spécifique.
     *
     * @param resource la ressource pour laquelle créer le panneau.
     * @return un objet JPanel représentant graphiquement la ressource.
     */
    private JPanel createResourcePanel(Resource resource) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(100, 120));
        panel.setBackground(new Color(70, 70, 70));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel quantityLabel = new JLabel("Quantité: " + resource.getNumber(), JLabel.CENTER);
        quantityLabel.setForeground(Color.WHITE);
        JLabel imageLabel = new JLabel(new ImageIcon(resource.getResizedImage()));
        JLabel nameLabel = new JLabel(resource.getName(), JLabel.CENTER);
        nameLabel.setForeground(Color.WHITE);

        panel.add(quantityLabel, BorderLayout.NORTH);
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(nameLabel, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Met à jour un panneau existant pour refléter une ressource donnée.
     *
     * @param panel le panneau à mettre à jour.
     * @param resource la ressource associée.
     */
    private void updateResourcePanel(JPanel panel, Resource resource) {
        JLabel quantityLabel = (JLabel) panel.getComponent(0);
        JLabel imageLabel = (JLabel) panel.getComponent(1);
        JLabel nameLabel = (JLabel) panel.getComponent(2);

        quantityLabel.setText("Quantité: " + resource.getNumber());
        imageLabel.setIcon(new ImageIcon(resource.getResizedImage()));
        nameLabel.setText(resource.getName());
    }

    /**
     * Crée un panneau graphique pour une machine spécifique.
     *
     * @param machine la machine pour laquelle créer le panneau.
     * @return un objet JPanel représentant graphiquement la machine.
     */
    private JPanel createMachinePanel(Machine machine) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(100, 120));
        panel.setBackground(new Color(70, 70, 70));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel quantityLabel = new JLabel("Quantité: " + machines.get(machine.getClass().getSimpleName()),
                JLabel.CENTER);
        quantityLabel.setForeground(Color.WHITE);
        JLabel imageLabel = new JLabel(new ImageIcon(machine.getImage()));
        JLabel typeLabel = new JLabel(machine.getClass().getSimpleName(), JLabel.CENTER);
        typeLabel.setForeground(Color.WHITE);

        panel.add(quantityLabel, BorderLayout.NORTH);
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(typeLabel, BorderLayout.SOUTH);

        // Écouteur de clic sur le panneau
        /*
         * panel.addMouseListener(new MouseAdapter() {
         * 
         * @Override
         * public void mouseClicked(MouseEvent e) {
         * handleMachineClick(machine); // Gérer le clic sur cette machine
         * }
         * });
         */

        return panel;
    }

    /**
     * Gère le clic sur une machine dans l'inventaire.
     * 
     * private void handleMachineClick(Machine machine) {
     * // Notifier GameWindow pour tenter de placer la machine
     * interactionHandler.placeMachineFromInventory(machine);
     * }
     */

    /**
     * Met à jour un panneau existant pour une machine.
     * 
     * @param panel 
     * @param machine
     */
    private void updateMachinePanel(JPanel panel, Machine machine) {
        JLabel quantityLabel = (JLabel) panel.getComponent(0);
        JLabel imageLabel = (JLabel) panel.getComponent(1);
        JLabel typeLabel = (JLabel) panel.getComponent(2);

        quantityLabel.setText("Quantité: " + machines.get(machine.getClass().getSimpleName()));
        imageLabel.setIcon(new ImageIcon(machine.getImage()));
        typeLabel.setText(machine.getClass().getSimpleName());
    }

    /**
     * Indique qu'une mise à jour est nécessaire.
     */
    public void markNeedsUpdate() {
        needsUpdate = true;
    }

    /**
     * Ouvre ou ferme l'inventaire en fontion de son état actuel.
     */
    public void toggleVisibility() {
        if (inventoryFrame.isVisible()) {
            inventoryFrame.setVisible(false);
        } else {
            renderContent();
            inventoryFrame.setVisible(true);
        }
    }

    /**
     * Vérifie si une machine d'un type donné est présente dans l'inventaire.
     *
     * @param machineType le type de la machine à vérifier.
     * @return true si la machine est présente, false sinon.
     */
    public boolean hasMachine(String machineType) {
        for (Machine machine : machineList) {
            if (machine.getType() == machineType) {
                return true;
            }
        }
        return false;
    }

    /**
     * Supprime une machine de l'inventaire. Si la quantité atteint zéro,
     * le type de machine est retiré.
     *
     * @param machine la machine à retirer.
     * @return true si la suppression a réussi, false sinon.
     */
    public boolean removeMachineFromInventory(Machine machine) {
        if (machineList.contains(machine)) {
            machineList.remove(machine);
            String machineType = machine.getClass().getSimpleName();
            machines.put(machineType, machines.get(machineType) - 1);

            if (machines.get(machineType) <= 0) {
                machines.remove(machineType); // Supprimer le type si la quantité est 0
            }

            markNeedsUpdate();
            return true;
        }
        return false;
    }

    /**
     * Retire une quantité spécifique d'une ressource de l'inventaire.
     *
     * @param resourceName le nom de la ressource à retirer.
     * @param quantity la quantité à retirer.
     */
    public void removeResource(String resourceName, int quantity) {
        for (Resource resource : resources) {
            if (resource.getName().equals(resourceName) && resource.getNumber() >= quantity) {
                resource.reduceNumber(quantity);
                if (resource.getNumber() == 0) {
                    resources.remove(resource);
                }
                break;
            }
        }
    }
}
