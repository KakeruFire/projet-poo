package Sprite;

import java.awt.Graphics;
import java.util.ArrayList;

import Map.GameMap;
import ui.MachineSettingsUi;
import ui.MachineUi;

/**
 * Classe représentant une machine de type Collector, utilisée pour récolter des ressources.
 */
public class Collector extends Machine {
    private Resource resourceType;
    private long collectionTime;
    private long lastCollectionTime;

    private static String imagePath = "Buildings/Collector.png";
    private static int width = 40;
    private static int height = 40;
    private static int price = 50 ;

    /**
     * Constructeur de la classe Collector.
     *
     * @param resourceType Type de ressource collectée.
     * @param capacity     Capacité maximale de stockage de la machine.
     * @param x            Position X de la machine.
     * @param y            Position Y de la machine.
     */
    public Collector(Resource resourceType, int capacity, int x, int y) {
        super("Collector", capacity, imagePath, x, y, width, height, price);
        this.resourceType = resourceType;
        this.collectionTime = 1000;
        this.lastCollectionTime = 0;
    }

    public Resource getResourceType() {
        return resourceType;
    }

    
    public void setResourceType(Resource resourceType) {
        this.resourceType = resourceType;
    }

    @Override
    public void operate() {
        if (!isFull()) {
            System.out.println("Récolte en cours...");
        } else {
            System.out.println("Inventaire plein pour cette Récolteuse.");
        }
    }

    @Override
    public void update(GameMap map) {
        if (!isFull()) {
            checkAndHarvest(map);
            lastCollectionTime++;
            if (lastCollectionTime >= collectionTime) {
                addResource(resourceType);
                lastCollectionTime = 0;
            }
        } else {
            System.out.println("Récolteuse : Inventaire plein");
        }
    }

    @Override
    public void render(Graphics gc) {
        MachineUi.renderMachine(gc, this);
    }

    private void checkAndHarvest(GameMap map) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                Resource resource = map.getResourceAt(getX() + dx, getY() + dy);
                if (resource != null && resource.isAvailable()) {
                    resource.collect();
                    addResource(resource);
                }
            }
        }
    }

public void configure(GameMap map, MachineSettingsUi settingsUi) {
    ArrayList<Resource> adjacentResources = getAdjacentResources(map);
    settingsUi.toggleVisibility();
    settingsUi.render(null, adjacentResources); // Remplacer `null` par le `Graphics` actuel
}

private ArrayList<Resource> getAdjacentResources(GameMap map) {
    ArrayList<Resource> resources = new ArrayList<>();
    for (int dx = -1; dx <= 1; dx++) {
        for (int dy = -1; dy <= 1; dy++) {
            if (dx == 0 && dy == 0) continue;
            Resource resource = map.getResourceAt(getX() + dx, getY() + dy);
            if (resource != null) {
                resources.add(resource);
            }
        }
    }
    return resources;
}

}
