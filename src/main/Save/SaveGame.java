package Save;

import java.io.FileWriter;
import java.io.IOException;

public class SaveGame {
    public static void SaveGameToJSon(GameState gs, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)){
            String json = "{\n" +
                        " \"avatarX\": " + gs.getAvatar().getCellX() + ",\n" +
                        " \"avatarY\": " + gs.getAvatar().getCellY() + "\n" +
            "}";
            writer.write(json);
            System.out.println("Partie sauvegardée");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
