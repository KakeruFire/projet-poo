package Sprite.ResourceType;

public class Avoine extends Terre {
    private static String imagePath = "Resources/Avoine.png" ;
    public Avoine() {
        super("Avoine", 1, 2000, "Avoine Brute", 0, 0, imagePath,15);
    }

    public Avoine(int x, int y) {
        super("Avoine", 1, 2000, "Avoine Brute", x, y, imagePath,15);
    }
}
