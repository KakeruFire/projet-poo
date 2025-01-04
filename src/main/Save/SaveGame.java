package Save;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

import Map.CellPanel;
import Sprite.Resource;
import ui.Inventory;

public class SaveGame {

    private static final String SAVE_FILE = "savegame.json";

    // Sauvegarder l'état du jeu dans un fichier JSON
    public static void saveGame(GameState gameState) {
        try (FileWriter writer = new FileWriter(SAVE_FILE)) {
            writer.write("{\n");
            writer.write("\"avatar\": " + avatarStateToJson(gameState.getAvatar()) + ",\n");
            writer.write("\"resources\": " + resourcesToJson(gameState.getResources()) + ",\n");
            writer.write("\"market\": " + marketStateToJson(gameState.getMarket()) + "\n");
            writer.write("}");
            System.out.println("Jeu sauvegardé avec succès !");
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    // Charger l'état du jeu depuis un fichier JSON
    public static GameState loadGame() {
        GameState gameState = new GameState();
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }

            // Analyser le JSON manuellement (si pas de dépendance comme Jackson)
            String jsonString = json.toString();
            gameState.setAvatar(parseAvatarState(jsonString));
            gameState.setResources(parseResourceStates(jsonString));
            gameState.setMarket(parseMarketState(jsonString));

            System.out.println("Jeu chargé avec succès !");
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
        }
        return gameState;
    }

    // Convertir l'état de l'avatar en JSON
    private static String avatarStateToJson(AvatarState avatar) {
    ArrayList<ResourceState> resourceStates = avatar.getInventory().getResources()
        .stream()
        .map(SaveGame::convertToResourceState) // Conversion Resource -> ResourceState
        .collect(Collectors.toCollection(ArrayList::new));

    return "{"
        + "\"cellX\": " + avatar.getCellX() + ","
        + "\"cellY\": " + avatar.getCellY() + ","
        + "\"money\": " + avatar.getMoney() + ","
        + "\"inventory\": " + resourcesToJson(resourceStates)
        + "}";
}

    // Convertir une liste de ressources en JSON
    private static String resourcesToJson(ArrayList<ResourceState> resources) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < resources.size(); i++) {
            ResourceState res = resources.get(i);
            json.append("{")
                    .append("\"name\": \"").append(res.getName()).append("\",")
                    .append("\"rarity\": ").append(res.getRarity()).append(",")
                    .append("\"harvestTime\": ").append(res.getHarvestTime()).append(",")
                    .append("\"isAvailable\": ").append(res.isAvailable()).append(",")
                    .append("\"number\": ").append(res.getNumber()).append(",")
                    .append("\"price\": ").append(res.getPrice()).append(",")
                    .append("\"x\": ").append(res.getX()).append(",")
                    .append("\"y\": ").append(res.getY())
                    .append("}");
            if (i < resources.size() - 1)
                json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    // Convertir l'état du marché en JSON
    private static String marketStateToJson(MarketState market) {
        return "{"
                + "\"x\": " + market.getX() + ","
                + "\"y\": " + market.getY() + ","
                + "\"resources\": " + resourcesToJson(market.getResources()) + ","
                + "\"prices\": " + market.getPrices().toString()
                + "}";
    }

    // Parsing des données depuis le JSON
    private static AvatarState parseAvatarState(String json) {
        // Implémentez le parsing manuel ou utilisez des expressions régulières pour
        // extraire les données
        int cellX = extractIntValue(json, "\"cellX\": ");
        int cellY = extractIntValue(json, "\"cellY\": ");
        int money = extractIntValue(json, "\"money\": ");
        ArrayList<Resource> inventory = new ArrayList<>(); // Implémenter un parsing des ressources ici
        return new AvatarState(money, new Inventory(), cellX, cellY); // Remplir l'inventaire correctement
    }

    private static ArrayList<ResourceState> parseResourceStates(String json) {
        // Implémentez le parsing manuel des ressources
        return new ArrayList<>(); // À compléter
    }

    private static MarketState parseMarketState(String json) {
        // Implémentez le parsing manuel du marché
        return new MarketState(0, 0, new ArrayList<>(), new HashMap<>()); // À compléter
    }

    private static int extractIntValue(String json, String key) {
        int index = json.indexOf(key);
        if (index != -1) {
            int startIndex = index + key.length();
            int endIndex = json.indexOf(",", startIndex);
            if (endIndex == -1)
                endIndex = json.indexOf("}", startIndex);
            return Integer.parseInt(json.substring(startIndex, endIndex).trim());
        }
        return 0;
    }

    private static ResourceState convertToResourceState(Resource resource) {
        return new ResourceState(
                resource.getName(),
                resource.getRarity(),
                resource.getHarvestTime(),
                resource.isAvailable(),
                resource.getNumber(),
                resource.getPrice(),
                resource.getX() / CellPanel.CELL_SIZE,
                resource.getY() / CellPanel.CELL_SIZE);
    }

}