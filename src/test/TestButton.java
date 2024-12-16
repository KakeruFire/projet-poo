import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ui.Button;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class TestButton {

    private Button buttonWithImage;
    private Button buttonWithoutImage;
    
    @BeforeEach
    public void setUp() {
        // Simulation d'une image
        BufferedImage img = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);

        buttonWithImage = new Button(img, 50, 50, 100, 40, "Button 1");
        buttonWithoutImage = new Button(200, 200, 150, 50, "Button 2");
    }

    @Test
    public void testIsClicked(){
        // Test avec une position dans le bouton
        assertTrue(buttonWithImage.isClicked(60, 60));
        assertTrue(buttonWithImage.isClicked(149, 89)); // Limite intérieure
    }
    
}