package Sprite.ResourceType;

public class Pig extends Animal {
    public Pig(int x, int y, int width, int height, String imagePath) {
        super("Cochon", 3, 7000, "Bacon", 15000, x, y, width, height, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 8000; // Temps de recharge après récolte
    }

    @Override
    public void makeSound() {
        System.out.println("Grouik !");
    }
}
