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

/**
 * La classe SaveGame gère la sauvegarde et le chargement de l'état du jeu
 * dans un fichier JSON. Elle permet de sauvegarder l'avatar, les ressources,
 * et le marché, ainsi que de les restaurer.
 * 
 * @version 1.0
 */
public class SaveGame {

    private static final String SAVE_FILE = "savegame.json";

    /**
     * Sauvegarde l'état du jeu dans un fichier JSON.
     * 
     * @param gameState l'état du jeu à sauvegarder.
     */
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

    /**
     * Charge l'état du jeu depuis un fichier JSON.
     * 
     * @return un objet GameState représentant l'état du jeu chargé.
     */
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

    /**
     * Convertit l'état de l'avatar en une représentation JSON.
     * 
     * @param avatar l'état de l'avatar.
     * @return une chaîne JSON représentant l'état de l'avatar.
     */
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

    /**
     * Convertit une liste d'états de ressources en une représentation JSON.
     * 
     * @param resources la liste des états de ressources.
     * @return une chaîne JSON représentant les ressources.
     */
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

    /**
     * Convertit l'état du marché en une représentation JSON.
     * 
     * @param market l'état du marché.
     * @return une chaîne JSON représentant le marché.
     */
    private static String marketStateToJson(MarketState market) {
        return "{"
                + "\"x\": " + market.getX() + ","
                + "\"y\": " + market.getY() + ","
                + "\"resources\": " + resourcesToJson(market.getResources()) + ","
                + "\"prices\": " + market.getPrices().toString()
                + "}";
    }

    /**
     * Analyse une chaîne JSON pour extraire l'état de l'avatar.
     * 
     * @param json la chaîne JSON.
     * @return un objet AvatarState représentant l'état de l'avatar.
     */
    private static AvatarState parseAvatarState(String json) {
        // Implémentez le parsing manuel ou utilisez des expressions régulières pour
        // extraire les données
        int cellX = extractIntValue(json, "\"cellX\": ");
        int cellY = extractIntValue(json, "\"cellY\": ");
        int money = extractIntValue(json, "\"money\": ");
        ArrayList<Resource> inventory = new ArrayList<>(); // Implémenter un parsing des ressources ici
        return new AvatarState(money, new Inventory(), cellX, cellY); // Remplir l'inventaire correctement
    }

    /**
     * Analyse une chaîne JSON pour extraire la liste des ressources.
     * 
     * @param json la chaîne JSON.
     * @return une liste d'états de ressources.
     */
    private static ArrayList<ResourceState> parseResourceStates(String json) {
        // Implémentez le parsing manuel des ressources
        return new ArrayList<>(); // À compléter
    }

    /**
     * Analyse une chaîne JSON pour extraire l'état du marché.
     * 
     * @param json la chaîne JSON.
     * @return un objet MarketState représentant l'état du marché.
     */
    private static MarketState parseMarketState(String json) {
        // Implémentez le parsing manuel du marché
        return new MarketState(0, 0, new ArrayList<>(), new HashMap<>()); // À compléter
    }

    /**
     * Extrait une valeur entière d'une chaîne JSON à partir d'une clé.
     * 
     * @param json la chaîne JSON.
     * @param key  la clé dont on veut extraire la valeur.
     * @return la valeur entière associée à la clé.
     */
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

    /**
     * Extrait une valeur entière d'une chaîne JSON à partir d'une clé.
     * 
     * @param json la chaîne JSON.
     * @param key  la clé dont on veut extraire la valeur.
     * @return la valeur entière associée à la clé.
     */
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