package Sprite.ResourceType;

public class Eggs extends Animal {
    private static String imagePath = "Resources/Eggs.jpg" ;
    public Eggs() {
        super("Eggs", 1, 2000, "Œuf", 5000,15, 0,0, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 3000; // Temps de recharge après récolte
    }
}
