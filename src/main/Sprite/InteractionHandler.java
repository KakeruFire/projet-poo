package Sprite;

import java.util.ArrayList;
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
    
}