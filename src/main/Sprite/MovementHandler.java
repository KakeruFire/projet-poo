package Sprite ;
public class MovementHandler {
    private int pixelX, pixelY;
    private int targetX, targetY;
    private static final int SPEED = 4;

    public MovementHandler(int startX, int startY, int cellSize) {
        this.pixelX = startX * cellSize;
        this.pixelY = startY * cellSize;
        this.targetX = pixelX;
        this.targetY = pixelY;
    }

    public void updatePosition() {
        if (pixelX < targetX) pixelX = Math.min(pixelX + SPEED, targetX);
        if (pixelX > targetX) pixelX = Math.max(pixelX - SPEED, targetX);
        if (pixelY < targetY) pixelY = Math.min(pixelY + SPEED, targetY);
        if (pixelY > targetY) pixelY = Math.max(pixelY - SPEED, targetY);
    }

    public boolean isAtTarget() {
        return pixelX == targetX && pixelY == targetY;
    }

    public void setTarget(int cellX, int cellY, int cellSize) {
        this.targetX = cellX * cellSize;
        this.targetY = cellY * cellSize;
    }

    public int getPixelX() {
        return pixelX;
    }

    public int getPixelY() {
        return pixelY;
    }
}
