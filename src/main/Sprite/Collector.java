package Sprite;

import java.awt.Graphics;
import java.util.ArrayList;

import Map.GameMap;
import ui.Inventory;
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
    public Collector(Resource resourceType, int capacity, int x, int y, Inventory inventory) {
        super("Collector", capacity, imagePath, x, y, width, height, price,inventory);
        this.resourceType = resourceType;
        this.collectionTime = 1000;
        this.lastCollectionTime = 0;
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
        if (isBeingPlaced()) {
            return; // La machine est en cours de placement
        }
        if (!isFull()) {
            collectResource(map);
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
        super.render(gc);
    }

    private void collectResource(GameMap map) {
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

    public void setSelectedResource(Resource resource) {
        this.resourceType = resource;
    }

    public boolean isConfigured() {
        return resourceType != null;
    }

    public Resource getSelectedResource() {
        return resourceType;
    }
}
