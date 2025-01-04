package Save;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class SaveGame {

    private static final String SAVE_FILE = "savegame.json";

    // Méthode pour sauvegarder l'état du jeu
    public static void saveGame(GameState gameState) {
        JSONObject json = new JSONObject();

        // Sauvegarde de l'avatar
        AvatarState avatarState = gameState.getAvatar();
        JSONObject avatarJson = new JSONObject();
        avatarJson.put("cellX", avatarState.getCellX());
        avatarJson.put("cellY", avatarState.getCellY());
        avatarJson.put("money", avatarState.getMoney());

        // Sauvegarde de l'inventaire
        JSONArray inventoryJson = new JSONArray();
        for (Resource resource : avatarState.getInventory()) {
            JSONObject resourceJson = new JSONObject();
            resourceJson.put("name", resource.getName());
            resourceJson.put("rarity", resource.getRarity());
            resourceJson.put("number", resource.getNumber());
            resourceJson.put("price", resource.getPrice());
            inventoryJson.put(resourceJson);
        }
        avatarJson.put("inventory", inventoryJson);
        json.put("avatar", avatarJson);

        // Sauvegarde des ressources
        JSONArray resourcesJson = new JSONArray();
        for (ResourceState resourceState : gameState.getResources()) {
            JSONObject resourceJson = new JSONObject();
            resourceJson.put("name", resourceState.getName());
            resourceJson.put("x", resourceState.getX());
            resourceJson.put("y", resourceState.getY());
            resourceJson.put("number", resourceState.getNumber());
            resourceJson.put("price", resourceState.getPrice());
            resourceJson.put("rarity", resourceState.getRarity());
            resourcesJson.put(resourceJson);
        }
        json.put("resources", resourcesJson);

        // Sauvegarde du marché
        MarketState marketState = gameState.getMarket();
        JSONObject marketJson = new JSONObject();
        marketJson.put("x", marketState.getX());
        marketJson.put("y", marketState.getY());

        JSONArray marketResourcesJson = new JSONArray();
        for (ResourceState resourceState : marketState.getResources()) {
            JSONObject resourceJson = new JSONObject();
            resourceJson.put("name", resourceState.getName());
            resourceJson.put("x", resourceState.getX());
            resourceJson.put("y", resourceState.getY());
            resourceJson.put("number", resourceState.getNumber());
            resourceJson.put("price", resourceState.getPrice());
            marketResourcesJson.put(resourceJson);
        }
        marketJson.put("resources", marketResourcesJson);
        json.put("market", marketJson);

        // Écriture dans le fichier
        try (FileWriter file = new FileWriter(SAVE_FILE)) {
            file.write(json.toString(4)); // Indentation pour lisibilité
            System.out.println("Jeu sauvegardé avec succès !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour charger l'état du jeu
    public static GameState loadGame() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }

            JSONObject json = new JSONObject(content.toString());
            GameState gameState = new GameState();

            // Chargement de l'avatar
            JSONObject avatarJson = json.getJSONObject("avatar");
            ArrayList<Resource> inventory = new ArrayList<>();
            JSONArray inventoryJson = avatarJson.getJSONArray("inventory");
            for (int i = 0; i < inventoryJson.length(); i++) {
                JSONObject resourceJson = inventoryJson.getJSONObject(i);
                Resource resource = new Resource(
                    resourceJson.getString("name"),
                    resourceJson.getInt("rarity"),
                    0, // Vous pouvez personnaliser
                    resourceJson.getInt("number"),
                    0, // X par défaut
                    0, // Y par défaut
                    resourceJson.getInt("price")
                ) {
                    @Override
                    public long getCooldownDuration() {
                        return 0; // Par défaut
                    }
                };
                inventory.add(resource);
            }

            AvatarState avatarState = new AvatarState(
                avatarJson.getInt("money"),
                inventory,
                avatarJson.getInt("cellX"),
                avatarJson.getInt("cellY")
            );
            gameState.setAvatar(avatarState);

            // Chargement des ressources
            JSONArray resourcesJson = json.getJSONArray("resources");
            ArrayList<ResourceState> resourceStates = new ArrayList<>();
            for (int i = 0; i < resourcesJson.length(); i++) {
                JSONObject resourceJson = resourcesJson.getJSONObject(i);
                ResourceState resourceState = new ResourceState(
                    resourceJson.getString("name"),
                    resourceJson.getInt("rarity"),
                    0, // Vous pouvez personnaliser
                    true,
                    resourceJson.getInt("number"),
                    resourceJson.getInt("price"),
                    resourceJson.getInt("x"),
                    resourceJson.getInt("y")
                );
                resourceStates.add(resourceState);
            }
            gameState.setResources(resourceStates);

            // Chargement du marché
            JSONObject marketJson = json.getJSONObject("market");
            ArrayList<ResourceState> marketResources = new ArrayList<>();
            JSONArray marketResourcesJson = marketJson.getJSONArray("resources");
            for (int i = 0; i < marketResourcesJson.length(); i++) {
                JSONObject resourceJson = marketResourcesJson.getJSONObject(i);
                ResourceState resourceState = new ResourceState(
                    resourceJson.getString("name"),
                    resourceJson.getInt("rarity"),
                    0, // Vous pouvez personnaliser
                    true,
                    resourceJson.getInt("number"),
                    resourceJson.getInt("price"),
                    resourceJson.getInt("x"),
                    resourceJson.getInt("y")
                );
                marketResources.add(resourceState);
            }

            MarketState marketState = new MarketState(
                marketJson.getInt("x"),
                marketJson.getInt("y"),
                marketResources,
                new HashMap<>()
            );
            gameState.setMarket(marketState);

            System.out.println("Jeu chargé avec succès !");
            return gameState;

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null; // Retourne null si le chargement échoue
    }
}