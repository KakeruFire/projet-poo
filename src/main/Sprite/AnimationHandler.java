package Sprite; 
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

import core.Direction;

public class AnimationHandler {
    private Map<Direction, BufferedImage[]> animations;
    private BufferedImage currentImage;
    private int animationIndex;
    private int animationSpeed;
    private int animationCounter;

    public AnimationHandler(int animationSpeed) {
        this.animations = new HashMap<>();
        this.animationSpeed = animationSpeed;
        this.animationCounter = 0;
    }

    public void loadAnimation(Direction direction, BufferedImage[] frames) {
        animations.put(direction, frames);
    }

    public void updateAnimation(Direction currentDirection, boolean isMoving) {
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

    public BufferedImage getCurrentImage() {
        return currentImage;
    }
}
