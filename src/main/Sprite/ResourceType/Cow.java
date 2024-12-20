package Sprite.ResourceType;

public class Cow extends Animal {
    public Cow(int x, int y, int width, int height, String imagePath) {
        super("Vache", 2, 5000, "Lait", 10000, x, y, width, height, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 6000; // Temps de recharge après récolte
    }

    @Override
    public void makeSound() {
        System.out.println("Meuh !");
    }
}
