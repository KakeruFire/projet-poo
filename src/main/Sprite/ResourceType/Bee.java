package Sprite.ResourceType;

public class Bee extends Animal {
    private static String imagePath = "Resources/Bee.jpg" ;
    public Bee() {
        super("Abeille", 3, 7000, "Miel", 15000, 30, 0, 0, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 8000; // Temps de recharge après récolte
    }

    @Override
    public void makeSound() {
        System.out.println("Bzzzz !");
    }
}
