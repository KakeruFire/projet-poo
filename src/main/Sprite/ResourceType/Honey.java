package Sprite.ResourceType;

public class Honey extends Animal {
    private static String imagePath = "Resources/Honey.jpg" ;
    public Honey() {
        super("Honey", 3, 7000, "Miel", 15000, 30, 0, 0, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 8000; // Temps de recharge après récolte
    }
}
