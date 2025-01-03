package Sprite;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Map.CellPanel;
import Save.ResourceState;
import Sprite.ResourceType.Wood;
import ui.ResourceLoader;

public abstract class Resource extends Sprite {
    private String name; // Nom de la ressource (ex: "Wood", "Stone")
    private int rarity; // Rareté de la ressource (1 = commun, 5 = très rare)
    private int harvestTime; // Temps de récolte (en ms)
    private boolean isAvailable; // Indique si la ressource est prête à être récoltée
    private long cooldownEndTime; // Temps après lequel la ressource sera disponible
    private boolean isHarvesting; // Indique si une récolte laborieuse est en cours
    private long harvestingStartTime; // Temps de début de la récolte laborieuse
    private int number; // Nombre limite de ressource à un endroit

    private BufferedImage resizedImage; // Image redimensionnée

    private int price;
    private static final int width = 35;
    private static final int height = 35;

    // Constructeur
    public Resource(String name, int rarity, int harvestTime, int x, int y, String imagePath, int number, int price) {
        super(imagePath, x * CellPanel.CELL_SIZE, y * CellPanel.CELL_SIZE, width, height);
        this.name = name;
        this.rarity = rarity;
        this.harvestTime = harvestTime;
        this.isAvailable = true;
        this.cooldownEndTime = 0;
        this.isHarvesting = false;
        this.number = number;
        this.price = price;
    }

    // Méthode pour collecter la ressource
    public void collect() {
        if (isAvailable) {
            System.out.println("recolte instante active");
            // Si la récolte est instantanée
            instantHarvest();
        } else if (!isHarvesting) {
            System.out.println("recolte laborieuse active");
            // Si la récolte est laborieuse
            startLaboriousHarvest();
        }
    }

    // Méthode pour démarrer une récolte laborieuse
    public void startLaboriousHarvest() {
        if (isAvailable && !isHarvesting) {
            isHarvesting = true;
            harvestingStartTime = System.currentTimeMillis();
        }
    }

    // Méthode pour terminer une récolte laborieuse
    public void finishLaboriousHarvest() {
        if (isHarvesting) {
            isHarvesting = false;
            isAvailable = false;
            number--;
            cooldownEndTime = System.currentTimeMillis() + getCooldownDuration();
            System.out.println(name + " récolté avec succès !");
        }
    }

    // Méthode pour récolte instantanée
    public void instantHarvest() {
        if (isAvailable) {
            isAvailable = false;
            cooldownEndTime = System.currentTimeMillis() + getCooldownDuration();
            number--;

            System.out.println(name + " récolté instantanément !");
        }
    }

    // Méthode pour mettre à jour l'état de la ressource
    public void update() {
        long currentTime = System.currentTimeMillis();
        if (!isAvailable && currentTime >= cooldownEndTime) {
            isAvailable = true;
        }
        if (isHarvesting && currentTime - harvestingStartTime >= harvestTime) {
            finishLaboriousHarvest();
        }
    }

    // Méthode pour dessiner la ressource
    @Override
    public void render(Graphics gc) {
        super.render(gc);
        if (!isAvailable) {
            gc.drawString("Indisponible", getX(), getY() - 10);
        }
    }

    // Méthode abstraite pour définir la durée de recharge (cooldown)
    public abstract long getCooldownDuration();

    // Getters et setters
    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public int getHarvestTime() {
        return harvestTime;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getNumber() {
        return number;
    }

    public int getPrice() {
        return price;
    }

    public String getImagePath() {
        return this.getImagePath();
    }

    public void setCooldownEndTime(long cooldownEndTime) {
        this.cooldownEndTime = cooldownEndTime;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setHarvesting(boolean isHarvesting) {
        this.isHarvesting = isHarvesting;
    }

    public String getDescription() {
        return name + " (Rarete: " + rarity + ", Disponible: " + number + ")";
    }

    public void reduceNumber(int quantity) {
        if (number >= quantity) {
            number -= quantity;
        } else {
            throw new IllegalArgumentException("Quantité insuffisante pour effectuer cette opération.");
        }
    }

    public void increaseNumber(int quantity) {
        number += quantity;
    }

    public void initializeResizedImage(int targetWidth, int targetHeight) {
        if (resizedImage == null && getImage() != null) {
            resizedImage = ResourceLoader.resizeImage(getImage(), targetWidth, targetHeight);
        }
    }

    public BufferedImage getResizedImage() {
        return resizedImage;
    }

    // ! Méthode pour la sauvegarde
    public ResourceState toState() {
        return new ResourceState(
                this.getName(),
                this.getRarity(),
                this.getHarvestTime(),
                this.isAvailable(),
                this.getNumber(),
                this.getPrice(),
                this.getCellX(), // Coordonnées X
                this.getCellY() // Coordonnées Y
        );
    }

    public static Resource fromState(ResourceState state) {
        // Exemple de gestion dynamique en fonction du nom de la ressource
        String name = state.getName();
        switch (name) {
            case "Wood":
                return new Wood(
                        state.getX(),
                        state.getY());
            // je rajouterai plus tard les ressources
            default:
                throw new IllegalArgumentException("Type de ressource inconnu : " + name);
        }
    }
}
