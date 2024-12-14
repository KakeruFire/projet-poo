package ui ;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ResourceLoader {
    public static BufferedImage loadImage(String path) {
        try {
            File imageFile = new File("src/assets/Images/" + path);  // Chemin relatif
            return ImageIO.read(imageFile);
        } catch (IOException | NullPointerException e) {
            System.err.println("Erreur lors du chargement de l'image : " + path);
            return null;
        }
    }
}
