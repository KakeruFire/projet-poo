package Sprite.ResourceType;

public class Chicken extends Animal {
    private static String imagePath = "Resources/chicken.jpg" ;
    public Chicken() {
        super("Poule", 1, 2000, "Œuf", 5000,15, 0,0, imagePath);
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
