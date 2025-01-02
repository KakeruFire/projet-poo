package Map;

import java.awt.*;
import java.awt.image.BufferedImage;
import Sprite.Sprite;
import Sprite.Collector;
import Sprite.Factory;
import Sprite.Machine;
import Sprite.Resource;
import ui.ResourceLoader;

public class CellPanel {
    public static int CELL_SIZE = 49 ;
    private int x;
    private int y;
    private Resource resource; // La ressource associée à cette cellule
    private Collector collector; // La machine associée à cette cellule
    private Factory factory; // La machine associée à cette cellule
    private Machine machine ;
    private boolean walkable;
    private boolean isMarket = false;

    private static BufferedImage grassImage;  // Déclaration statique pour un chargement unique
    private static BufferedImage roadImage;   // Déclaration statique pour un chargement unique

    public CellPanel(int x, int y, boolean walkable) {
        this.x = x;
        this.y = y;
        this.walkable = walkable;

        // Chargez les images seulement si elles n'ont pas déjà été chargées
        if (grassImage == null) {
            grassImage = ResourceLoader.loadImage("grassImage.jpg");
        }
        if (roadImage == null) {
            roadImage = ResourceLoader.loadImage("roadImage.jpg");
        }
    }

    public boolean isWalkable() {
        return walkable;
    }

    public static int getCellSize() {
        return CELL_SIZE;
    }

    public static void setCellSize(int newSize, java.util.List<Sprite> sprites) {
        if (newSize > 0) { // Ensure the size is valid
            CELL_SIZE = newSize;
        }
        // Redimensionner toutes les images des sprites
        for (Sprite sprite : sprites) {
            sprite.updateSize();
        }
    }

    public void setWalkable(boolean walk) {
        this.walkable = walk;
    }

    public boolean isMarket() {
        return isMarket;
    }

    public void setMarket(boolean isMarket) {
        this.walkable = false ;
        this.isMarket = isMarket;
    }

     // Associer une ressource à la cellule
    public void setResource(Resource resource) {
        this.resource = resource;
    }

    // Vérifier si la cellule contient une ressource
    public boolean containsResource() {
        return resource != null;
    }

    // Récupérer la ressource de la cellule
    public Resource getResource() {
        return resource;
    }

    // Associer une machine à la cellule
    public void setMachine(Machine machine) {
        this.machine = machine; // Stocker une référence générique à la machine

        if (machine instanceof Collector) {
            this.collector = (Collector) machine;
        } else if (machine instanceof Factory) {
            this.factory = (Factory) machine;
        }
        
        this.walkable = false; // Rendre la cellule non accessible
    }


    // Vérifier si une machine est installée
    public boolean hasMachine() {
        return collector != null;
    }

    // Supprimer la machine de la cellule
    public void removeMachine() {
        this.collector = null;
        this.walkable = true; // Rendre la cellule à nouveau accessible
    }

    // Récupérer la machine installée
    public Collector getMachine() {
        return collector;
    }

    public void render(Graphics g) {
        // Si la cellule est marchable, afficher l'image d'herbe, sinon afficher l'image de route ou un obstacle
        if (walkable) {
            if (grassImage != null) {
                g.drawImage(grassImage, x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE, null);
            } else {
                g.setColor(Color.GREEN);  // En cas de manque d'image, utiliser une couleur par défaut
                g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                System.out.println("Image herbe introuvable.");
            }
        } else {
            if (roadImage != null) {
                g.drawImage(roadImage, x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE, null);
            } else {
                g.setColor(Color.GRAY);  // En cas de manque d'image, utiliser une couleur par défaut
                g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                System.out.println("Image route introuvable.");
            }
        }
        // Dessiner la bordure des cellules
        g.setColor(Color.BLACK);
        g.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
    }
}
