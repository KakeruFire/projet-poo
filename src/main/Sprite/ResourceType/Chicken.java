package Sprite.ResourceType;

public class Chicken extends Animal {
    public Chicken(int x, int y, int width, int height, String imagePath) {
        super("Poule", 1, 2000, "Œuf", 5000, x, y, width, height, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 3000; // Temps de recharge après récolte
    }

    @Override
    public void makeSound() {
        System.out.println("Cocorico !");
    }
}
