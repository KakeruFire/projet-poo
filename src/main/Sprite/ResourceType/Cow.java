package Sprite.ResourceType;

public class Cow extends Animal {
    private static String imagePath = "Resources/Cow.jpg" ;
    public Cow() {
        super("Vache", 2, 5000, "Lait", 10000, 25, 0, 0, imagePath);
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
