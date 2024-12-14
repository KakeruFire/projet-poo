package core ;
import java.awt.event.KeyEvent;

public enum Direction {
    UP, DOWN, LEFT, RIGHT;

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
