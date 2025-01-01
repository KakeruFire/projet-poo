package Sprite;

import java.util.ArrayList;
import Map.GameMap;
import Map.CellPanel;
import ui.Inventory;

public class InteractionHandler {

    private Avatar avatar;
    private Inventory inventory;

    public InteractionHandler(Avatar avatar) {
        this.avatar = avatar;
        inventory = avatar.getInventory();
    }

    /**
     * Permet à l'avatar d'interagir avec une ressource.
     *
     * @param resource  La ressource avec laquelle interagir.
     * @param resources La liste des ressources présentes sur la carte.
     */
    public boolean interactWithResource(Resource resource, ArrayList<Resource> resources) {
        if (avatar.getCellX() == resource.getCellX() && avatar.getCellY() == resource.getCellY()) {
            resource.collect(); // Collecte de la ressource
            inventory.addResource(resource); // Ajout au stock de l'inventaire
            resources.remove(resource); // Suppression de la liste
            System.out.println("Ressource collectée : " + resource.getName());
            return true;
        }
        System.out.println("Aucune ressource disponible à cette position.");
        return false;
    }

    /**
     * Permet de placer une machine à une position donnée.
     *
     * @param map         La carte du jeu.
     * @param machineType Le type de machine à placer.
     * @param targetCellX La position X de la cellule cible.
     * @param targetCellY La position Y de la cellule cible.
     */
    public boolean placeMachine(GameMap map, Machine machine, int targetCellX, int targetCellY) {
        if (!inventory.removeMachineFromInventory(machine)) {
            System.out.println("La machine " + machine + " n'est pas disponible dans l'inventaire.");
            return false;
        }

        Machine machines;
        if (machine.equals("Collector")) {
            machines = new Collector(null, 10, targetCellX, targetCellY);
        } else {
            System.out.println("Type de machine non pris en charge : " + machine);
            return false;
        }

        if (map.isCellEmpty(targetCellX, targetCellY) && map.isAdjacentToResource(targetCellX, targetCellY)) {
            map.addMachine(targetCellX, targetCellY, machine);
            //machines.openConfigurationUI();
            System.out.println("Machine " + machine + " placée avec succès.");
            return true;
        } else {
            System.out.println("Impossible de placer la machine. Vérifiez la position.");
            avatar.getInventory().addMachine(machines); // Récupère la machine si échec
            return false;
        }
    }

    public boolean placeMachineFromInventory(GameMap map, Machine machine) {
        int targetCellX = avatar.getCellX() ;
        int targetCellY = avatar.getCellY() ;
        // Étape 1 : Vérifier si la machine est disponible dans l'inventaire
        if (!inventory.removeMachineFromInventory(machine)) {
            System.out.println("La machine " + machine + " n'est pas disponible dans l'inventaire.");
            return false;
        }
    
        // Étape 2 : Valider les coordonnées cibles
        if (!map.isCellEmpty(targetCellX, targetCellY)) {
            System.out.println("La case cible (" + targetCellX + ", " + targetCellY + ") n'est pas vide.");
            inventory.addMachine(machine); // Replacer la machine si échec
            return false;
        }
    
        // Vérifier si la cellule cible est adjacente à une ressource (optionnel)
        boolean adjacentToResource = map.isAdjacentToResource(targetCellX, targetCellY);
        if (!adjacentToResource) {
            System.out.println("La case cible (" + targetCellX + ", " + targetCellY + ") n'est pas adjacente à une ressource.");
            inventory.addMachine(machine); // Replacer la machine si échec
            return false;
        }
    
        // Étape 3 : Créer et placer la machine
        Machine machines;
        if (machine.getType().equals("Collector")) {
            machines = new Collector(null, 10, targetCellX, targetCellY);
        }else if (machine.getType().equals("Factory")) {
                machines = new Collector(null, 10, targetCellX, targetCellY);
        } else {
            // Gérer d'autres types de machines ici
            System.out.println("Type de machine inconnu : " + machine);
            inventory.addMachine(machine); // Replacer la machine si type invalide
            return false;
        }
    
        // Ajouter la machine au GameMap
        if (map.addMachine(targetCellX, targetCellY, machine)) {
            System.out.println("La machine " + machine + " a été placée avec succès.");
            return true;
        }
    
        // Si le placement échoue, remettre la machine dans l'inventaire
        System.out.println("Le placement de la machine " + machine + " a échoué.");
        inventory.addMachine(machine);
        return false;
    } 
    
    
}