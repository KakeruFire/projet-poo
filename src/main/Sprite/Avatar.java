package Sprite;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;
import java.util.Queue;

import core.Direction;
import core.KeyHandler;
import ui.Inventory;
import ui.MachineSettingsUi;
import ui.ResourceLoader;
import Map.CellPanel;
import Map.GameMap;

public class Avatar extends Sprite{
    private int pixelX, pixelY; // Position en pixels pour animation fluide
    private int targetX, targetY; // Position cible en pixels
    private static final int SPEED = 4; // Vitesse de déplacement en pixels par frame

    private int money;
    private Inventory inventory; // Inventaire de l'avatar
    //private boolean isHarvesting; // Indique si l'avatar est en train de récolter
    private Queue<Direction> movementQueue = new LinkedList<>();

    // Gestion des animations
    private Map<Direction, BufferedImage[]> animations;
    private BufferedImage currentImage; // Image actuelle à afficher
    private int animationIndex; // Index pour alterner les images
    private int animationSpeed = 10; // Change d'image toutes les 10 frames
    private int animationCounter; // Compteur pour gérer la vitesse d'animation
    private Direction currentDirection; // Direction actuelle
    private boolean isMoving; // État de mouvement

    public Avatar(String imagePath, int x, int y, int width, int height) {
        super(imagePath, x, y, width, height);
        this.money = 100 ;
        this.inventory = new Inventory();
        this.pixelX = x * CellPanel.CELL_SIZE;
        this.pixelY = y * CellPanel.CELL_SIZE;
        this.targetX = pixelX;
        this.targetY = pixelY;

        animations = new HashMap<>();
        loadAnimations();
        currentDirection = Direction.STAY;
        currentImage = animations.get(Direction.STAY)[0];
    }

    private void loadAnimations() {
        animations.put(Direction.STAY, new BufferedImage[]{
                ResourceLoader.loadImage("Avatar/stay.png")
        });
        animations.put(Direction.RIGHT, new BufferedImage[]{
                ResourceLoader.loadImage("Avatar/right1.png"),
                ResourceLoader.loadImage("Avatar/right2.png")
        });
        animations.put(Direction.LEFT, new BufferedImage[]{
                ResourceLoader.loadImage("Avatar/left1.png"),
                ResourceLoader.loadImage("Avatar/left2.png")
        });
        animations.put(Direction.UP, new BufferedImage[]{
                ResourceLoader.loadImage("Avatar/up1.png"),
                ResourceLoader.loadImage("Avatar/up2.png")
        });
        animations.put(Direction.DOWN, new BufferedImage[]{
                ResourceLoader.loadImage("Avatar/down1.png"),
                ResourceLoader.loadImage("Avatar/down2.png")
        });
    }

    public int getMoney() {
        return money;
    }

    // Définir un chemin à suivre
    public void setPath(GameMap map, int targetCellX, int targetCellY) {
        List<Direction> path = findPathDijkstra(map, getCellX(), getCellY(), targetCellX, targetCellY);
        if (path != null && !path.isEmpty()) {
            movementQueue.clear();
            movementQueue.addAll(path);
            System.out.println("Chemin trouvé vers (" + targetCellX + ", " + targetCellY + ") : " + path);
        } else {
            System.out.println("Impossible de trouver un chemin vers (" + targetCellX + ", " + targetCellY + ").");
        }
    }
    

    public void addMoney(int amount) {
        if (amount > 0) {
            money += amount;
        } else {
            System.out.println("Montant invalide.");
        }
    }

    public boolean isAdjacentTo(int targetX, int targetY){
        int dx = Math.abs(getX() - targetX);
        int dy = Math.abs(getY() - targetY);
        return dx <= 1 && dy <= 1;
    }


    // Méthode pour retirer de l'argent
    public boolean removeMoney(int amount) {
        if (amount <= money) {
            this.money -= amount;
            return true; // Retrait réussi
        }
        return false; // Pas assez d'argent
    }

    public void move(Direction direction, GameMap map, KeyHandler keyHandler) {
        // Si la touche est relâchée, on arrête le mouvement
        if (!keyHandler.isDirectionPressed(direction)) {
            isMoving = false;
            return; // Si la touche n'est plus enfoncée, l'avatar arrête de se déplacer
        }
    
        int newCellX = getCellX();
        int newCellY = getCellY();

        switch (direction) {
            case UP -> newCellY--;
            case DOWN -> newCellY++;
            case LEFT -> newCellX--;
            case RIGHT -> newCellX++;
        }

        if (map.canWalk(newCellX, newCellY)) {
            setCellX(newCellX);
            setCellY(newCellY);
            targetX = newCellX * CellPanel.CELL_SIZE;
            targetY = newCellY * CellPanel.CELL_SIZE;
            currentDirection = direction;
            isMoving = true; // Indique que l'avatar commence à bouger
        } else {
            isMoving = false; // Si le mouvement est bloqué, pas d'animation
        }
    }
    
    public void update(KeyHandler keyHandler, GameMap map) {
        if (pixelX == targetX && pixelY == targetY) {
            if (keyHandler.upPressed) move(Direction.UP, map,keyHandler);
            else if (keyHandler.downPressed) move(Direction.DOWN, map,keyHandler);
            else if (keyHandler.leftPressed) move(Direction.LEFT, map,keyHandler);
            else if (keyHandler.rightPressed) move(Direction.RIGHT, map,keyHandler);
        }
        smoothMove();
        updateAnimation();
    }

    private void updateAnimation() {
        if (!isMoving) {
            currentImage = animations.get(Direction.STAY)[0];
            return;
        }

        animationCounter++;
        if (animationCounter >= animationSpeed) {
            animationCounter = 0;
            animationIndex = (animationIndex + 1) % animations.get(currentDirection).length;
            currentImage = animations.get(currentDirection)[animationIndex];
        }
    }

    public void updateAnimation(GameMap map) {
        if (pixelX == targetX && pixelY == targetY) {
            Direction nextDirection = movementQueue.poll();
            if (nextDirection != null) {
                int newCellX = getCellX() + nextDirection.getDeltaX();
                int newCellY = getCellY() + nextDirection.getDeltaY();
                if (map.canWalk(newCellX, newCellY)) {
                    setCellX(newCellX);
                    setCellY(newCellY);
                    targetX = newCellX * CellPanel.CELL_SIZE;
                    targetY = newCellY * CellPanel.CELL_SIZE;
                    currentDirection = nextDirection; // Met à jour la direction
                    isMoving = true; // Indique que l'avatar est en mouvement
                }
            } else {
                isMoving = false; // Fin du chemin
            }
        }
        smoothMove();
        updateAnimation(); // Met à jour l'animation
    }
    

    private void smoothMove() {
        boolean wasMoving = isMoving; // Pour détecter la fin du mouvement
    
        if (pixelX < targetX) pixelX = Math.min(pixelX + SPEED, targetX);
        if (pixelX > targetX) pixelX = Math.max(pixelX - SPEED, targetX);
        if (pixelY < targetY) pixelY = Math.min(pixelY + SPEED, targetY);
        if (pixelY > targetY) pixelY = Math.max(pixelY - SPEED, targetY);
    
        // Si l'avatar atteint sa cible en pixels, il arrête de bouger
        if (pixelX == targetX && pixelY == targetY) {
            isMoving = false;
        }
    
        // Réinitialise l'animation si le mouvement s'arrête
        if (wasMoving && !isMoving) {
            currentDirection = Direction.STAY;
        }
    }
    

    public void interactWithResource(Resource resource, ArrayList<Resource> resources) {
        if (resource.getCellX() == this.getCellX() && resource.getCellY() == this.getCellY()) {
            // Marquer la ressource comme collectée
            resource.collect();
            // Ajouter la ressource à l'inventaire
            inventory.addResource(resource);
            // Retirer la ressource de la liste
            resources.remove(resource);
        }
    }  
    

    @Override
    public void render(Graphics gc) {
        if (getImage() != null) {
            gc.drawImage(currentImage, pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE, null);
        } else {
            gc.setColor(Color.RED);
            gc.fillOval(pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
        }
    }

    // Méthode pour récupérer l'inventaire de l'avatar
    public Inventory getInventory() {
        return inventory;
    }
    public List<Direction> findPathDijkstra(GameMap map, int startX, int startY, int targetX, int targetY) {
        // Vérifier si la cellule cible est accessible
        CellPanel targetCell = map.getCell(targetX, targetY);
        if (targetCell == null || !targetCell.isWalkable()) {
            System.out.println("La cellule cible (" + targetX + ", " + targetY + ") n'est pas accessible.");
            return null;
        }
    
        int rows = map.getRows();
        int cols = map.getCols();
    
        int[][] distances = new int[rows][cols];
        for (int[] row : distances) Arrays.fill(row, Integer.MAX_VALUE);
        distances[startY][startX] = 0;
    
        PriorityQueue<CellNode> queue = new PriorityQueue<>(Comparator.comparingInt(c -> c.cost));
        queue.add(new CellNode(startX, startY, 0, null));
    
        Direction[][] previousDirections = new Direction[rows][cols];
    
        while (!queue.isEmpty()) {
            CellNode current = queue.poll();
    
            if (current.x == targetX && current.y == targetY) {
                return reconstructPath(previousDirections, targetX, targetY);
            }
    
            for (Direction direction : Direction.values()) {
                int nextX = current.x + direction.getDeltaX();
                int nextY = current.y + direction.getDeltaY();
    
                if (map.isValidCell(nextX, nextY)) {
                    CellPanel neighbor = map.getCell(nextX, nextY);
                    if (neighbor != null && neighbor.isWalkable()) {
                        int newCost = current.cost + 1;
                        if (newCost < distances[nextY][nextX]) {
                            distances[nextY][nextX] = newCost;
                            previousDirections[nextY][nextX] = direction;
                            queue.add(new CellNode(nextX, nextY, newCost, direction));
                        }
                    }
                }
            }
        }
    
        System.out.println("Aucun chemin trouvé vers la cellule cible.");
        return null;
    }

// Reconstruit le chemin depuis la cellule cible jusqu'au départ
private List<Direction> reconstructPath(Direction[][] previousDirections, int targetX, int targetY) {
    List<Direction> path = new LinkedList<>();
    int x = targetX;
    int y = targetY;

    while (previousDirections[y][x] != null) {
        Direction direction = previousDirections[y][x];
        path.add(0, direction); // Ajoute au début de la liste
        x -= direction.getDeltaX();
        y -= direction.getDeltaY();
    }

    return path;
}


// Classe pour représenter une cellule dans la file de priorité
private static class CellNode {
    int x, y, cost;
    Direction direction;

    CellNode(int x, int y, int cost, Direction direction) {
        this.x = x;
        this.y = y;
        this.cost = cost;
        this.direction = direction;
    }
}

public int getCellFromPixelX(int pixelX) {
    return pixelX / CellPanel.CELL_SIZE;
}

public int getPixelFromCellY(int cellY) {
    return cellY * CellPanel.CELL_SIZE;
}

public boolean placeMachine(GameMap map, Collector collector, int targetCellX, int targetCellY) {
    // Vérifier que la case cible est vide
    if (!map.isCellEmpty(targetCellX, targetCellY)) {
        System.out.println("La case cible n'est pas vide.");
        return false;
    }

    // Vérifier que la case cible est adjacente à une case contenant une ressource
    boolean adjacentToResource = map.isAdjacentToResource(targetCellX, targetCellY);
    if (!adjacentToResource) {
        System.out.println("La case cible n'est pas adjacente à une ressource.");
        return false;
    }

    // Ajouter la machine à la case cible
    map.addMachine(targetCellX, targetCellY, collector);

    // Ouvrir l'écran de réglage pour configurer la machine
    collector.openConfigurationUI();

    System.out.println("Machine placée et configurée avec succès.");
    return true;
}

public boolean removeMachineFromInventory(String machineType) {
    if (inventory.hasMachine(machineType)) {
        inventory.removeMachine(machineType);
        return true;
    } else {
        System.out.println("Aucune machine de type " + machineType + " dans l'inventaire.");
        return false;
    }
} 

public boolean placeMachineFromInventory(GameMap map, String machineType, int targetCellX, int targetCellY) {
    if (!removeMachineFromInventory(machineType)) {
        System.out.println("La machine " + machineType + " n'est pas disponible dans l'inventaire.");
        return false;
    }

    if (machineType == "Collector"){
        Machine newCollMachine = new Collector(null, 10, targetCellX, targetCellY) ;
        };
    }
    if (placeMachine(map, machine, targetCellX, targetCellY)) {
        System.out.println("La machine " + machineType + " a été placée.");
        return true;
    }

    System.out.println("Le placement de la machine " + machineType + " a échoué.");
    inventory.addMachine(machine); // Si échec, rendre la machine
    return false;
}

}
