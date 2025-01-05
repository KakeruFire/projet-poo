package Sprite.ResourceType;

public class Milk extends Animal {
    private static String imagePath = "Resources/Milk.jpg";
    public Milk() {
        super("Milk", 2, 5000, "Lait", 10000, 25, 0, 0, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 6000; // Temps de recharge après récolte
    }
}
