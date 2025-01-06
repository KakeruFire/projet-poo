package Sprite.ResourceType;

public class Ble extends Terre {
    private static String imagePath = "Resources/Ble.png" ;
    public Ble() {
        super("Wheat", 1, 2500, "Farine", 0, 0, imagePath, 5);
    }

    public Ble(int x, int y) {
        super("Wheat", 1, 2500, "Farine", x, y, imagePath, 5);
    }
}
