package Sprite;

import java.awt.*;
import java.util.List;
import java.util.Queue;

import java.util.*;


import core.Direction;
import core.KeyHandler;
import ui.Inventory;
import Map.CellPanel;
import Map.Map;

public class Avatar extends Sprite{
    private int pixelX, pixelY; // Position en pixels pour animation fluide
    private int targetX, targetY; // Position cible en pixels
    private static final int SPEED = 5; // Vitesse de déplacement en pixels par frame

    private int money;
    private Inventory inventory; // Inventaire de l'avatar
    //private boolean isHarvesting; // Indique si l'avatar est en train de récolter
    private Queue<Direction> movementQueue = new LinkedList<>();

    public Avatar(String imagePath, int x, int y, int width, int height) {
        super(imagePath, x, y, width, height);
        this.money = 100 ;
        
        this.inventory = new Inventory();
        //this.isHarvesting = false;

        this.pixelX = x * CellPanel.CELL_SIZE;
        this.pixelY = y * CellPanel.CELL_SIZE;
        this.targetX = pixelX;
        this.targetY = pixelY;
    }

    public int getMoney() {
        return money;
    }

    // Définir un chemin à suivre
    public void setPath(Map map, int targetCellX, int targetCellY) {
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

    public void move(Direction direction, Map map, KeyHandler keyHandler) {
        // Si la touche est relâchée, on arrête le mouvement
        if (!keyHandler.isDirectionPressed(direction)) {
            return; // Si la touche n'est plus enfoncée, l'avatar arrête de se déplacer
        }
    
        int newCellX = getCellX();  // Coordonnée logique actuelle
        int newCellY = getCellY();
    
        // Calculer les nouvelles coordonnées logiques en fonction de la direction
        switch (direction) {
            case UP -> newCellY--;
            case DOWN -> newCellY++;
            case LEFT -> newCellX--;
            case RIGHT -> newCellX++;
        }
    
        // Vérifier si la case cible est walkable
        if (map.canWalk(newCellX, newCellY)) {
            // Mise à jour des coordonnées logiques et de la cible en pixels
            setCellX(newCellX);
            setCellY(newCellY);
            targetX = newCellX * CellPanel.CELL_SIZE;
            targetY = newCellY * CellPanel.CELL_SIZE;
        }
    }
    
    public void update(KeyHandler keyHandler, Map map) {
        if (pixelX == targetX && pixelY == targetY) {
            if (keyHandler.upPressed) move(Direction.UP, map,keyHandler);
            else if (keyHandler.downPressed) move(Direction.DOWN, map,keyHandler);
            else if (keyHandler.leftPressed) move(Direction.LEFT, map,keyHandler);
            else if (keyHandler.rightPressed) move(Direction.RIGHT, map,keyHandler);
        }
        smoothMove();
    }

    public void updateAnimation(Map map) {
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
                }
            }
        }
        smoothMove();
    }

    private void smoothMove() {
        if (pixelX < targetX) pixelX = Math.min(pixelX + SPEED, targetX);
        if (pixelX > targetX) pixelX = Math.max(pixelX - SPEED, targetX);
        if (pixelY < targetY) pixelY = Math.min(pixelY + SPEED, targetY);
        if (pixelY > targetY) pixelY = Math.max(pixelY - SPEED, targetY);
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
            gc.drawImage(getImage(), pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE, null);
        } else {
            gc.setColor(Color.RED);
            gc.fillOval(pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
        }
    }

    // Méthode pour récupérer l'inventaire de l'avatar
    public Inventory getInventory() {
        return inventory;
    }
    public List<Direction> findPathDijkstra(Map map, int startX, int startY, int targetX, int targetY) {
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

}
