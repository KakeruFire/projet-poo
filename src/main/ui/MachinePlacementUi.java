package ui;

import java.awt.Graphics;
import Map.GameMap;
import Sprite.Machine;

public class MachinePlacementUi {

    private Machine machineToPlace;
    private boolean isPlacing;

    public MachinePlacementUi() {
        this.isPlacing = false;
    }

    public void startPlacing(Machine machine) {
        this.machineToPlace = machine;
        this.isPlacing = true;
    }

    public void stopPlacing() {
        this.machineToPlace = null;
        this.isPlacing = false;
    }

    public void render(Graphics gc, int mouseX, int mouseY) {
        if (isPlacing && machineToPlace != null) {
            // Afficher une "ombre" de la machine
            gc.drawImage(machineToPlace.getImage(), mouseX, mouseY, null);
        }
    }

    public boolean placeMachine(GameMap map, int cellX, int cellY) {
        if (machineToPlace == null) {
            System.out.println("Aucune machine sélectionnée pour le placement.");
            return false;
        }
    
        if (!map.isCellEmpty(cellX, cellY) || !map.isAdjacentToResource(cellX, cellY)) {
            System.out.println("Impossible de placer la machine ici.");
            return false;
        }
    
        map.addSprite(machineToPlace);
        stopPlacing();
        System.out.println("Machine placée avec succès.");
        return true;
    }
    
}
