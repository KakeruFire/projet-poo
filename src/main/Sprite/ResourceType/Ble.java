package Sprite.ResourceType;

public class Ble extends Terre {
    private static String imagePath = "Resources/Ble.jpg" ;
    public Ble() {
        super("Blé", 1, 2500, "Farine", 0, 0, imagePath, 5);
    }

    public Ble(int x, int y) {
        super("Blé", 1, 2500, "Farine", x, y, imagePath, 5);
    }
}
