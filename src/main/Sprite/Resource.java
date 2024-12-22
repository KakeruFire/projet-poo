package Sprite;

import java.awt.Graphics;
import Map.CellPanel ;

public abstract class Resource extends Sprite {
    private String name;           // Nom de la ressource (ex: "Wood", "Stone")
    private int rarity;            // Rareté de la ressource (1 = commun, 5 = très rare)
    private int harvestTime;       // Temps de récolte (en ms)
    private boolean isAvailable;   // Indique si la ressource est prête à être récoltée
    private long cooldownEndTime;  // Temps après lequel la ressource sera disponible
    private boolean isHarvesting;  // Indique si une récolte laborieuse est en cours
    private long harvestingStartTime; // Temps de début de la récolte laborieuse
    private int number; // Nombre limite de ressource à un endroit

    // Constructeur
    public Resource(String name, int rarity, int harvestTime, int x, int y, int width, int height, String imagePath, int number) {
        super(imagePath, x * CellPanel.CELL_SIZE, y * CellPanel.CELL_SIZE, width, height);
        this.name = name;
        this.rarity = rarity;
        this.harvestTime = harvestTime;
        this.isAvailable = true;
        this.cooldownEndTime = 0;
        this.isHarvesting = false;
        this.number = number;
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

    public void setCooldownEndTime(long cooldownEndTime) {
        this.cooldownEndTime = cooldownEndTime;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setHarvesting(boolean isHarvesting) {
        this.isHarvesting = isHarvesting;
    }
}
