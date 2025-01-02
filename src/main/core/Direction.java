package core;
import java.awt.event.KeyEvent;

public enum Direction {
    UP(0, -1), 
    DOWN(0, 1), 
    LEFT(-1, 0), 
    RIGHT(1, 0), 
    STAY(0,0);

    private final int deltaX;
    private final int deltaY;

    Direction(int deltaX, int deltaY) {
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }

    public int getDeltaX() {
        return deltaX;
    }

    public int getDeltaY() {
        return deltaY;
    }

    public static Direction fromKeyCode(int keyCode) {
        return switch (keyCode) {
            case KeyEvent.VK_UP -> UP;
            case KeyEvent.VK_DOWN -> DOWN;
            case KeyEvent.VK_LEFT -> LEFT;
            case KeyEvent.VK_RIGHT -> RIGHT;
            default -> null;
        };
    }
}
