package Sprite ;

import core.Direction;

public class Hero {
    private int posX;
    private int posY;
    private int health;

    public Hero(String name, int startX, int startY) {
        this.posX = startX;
        this.posY = startY;
        this.health = 100; // Exemple : début avec 100 points de vie
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getHealth() {
        return health;
    }

    public void decreaseHealth(int amount) {
        health = Math.max(0, health - amount);
    }

    public void move(Direction direction) {
        switch (direction) {
            case UP -> posY--;
            case DOWN -> posY++;
            case LEFT -> posX--;
            case RIGHT -> posX++;
        }
    }
}
