package Save;

import java.util.ArrayList;
import java.util.List;

import Sprite.Resource;

public class GameState {
    private AvatarState avatar;
    private ArrayList<ResourceState> resources;
    // private ArrayList<MachineState> machines;
    private MarketState market;

    // * Getters et setters
    public AvatarState getAvatar() {
        return avatar;
    }

    public void setAvatar(AvatarState avatar) {
        this.avatar = avatar;
    }

    public List<ResourceState> getResources() {
        return resources;
    }

    public void setResources(ArrayList<ResourceState> resources) {
        this.resources = resources;
    }

    public MarketState getMarket() {
        return market;
    }

    public void setMarket(MarketState market) {
        this.market = market;
    }

    private GameState createGameState() {
        GameState gameState = new GameState();

        // Sauvegarder l'état de l'avatar
        AvatarState avatarState = new AvatarState();
        avatarState.setX(avatar.getX());
        avatarState.setY(avatar.getY());
        avatarState.setHealth(avatar.getHealth());
        avatarState.setInventory(avatar.getInventory().stream().map(Resource::getName).toList());
        gameState.setAvatar(avatarState);

        // Sauvegarder les ressources
        List<ResourceState> resourceStates = map.getResources().stream().map(resource -> {
            ResourceState state = new ResourceState();
            state.setType(resource.getType());
            state.setX(resource.getX());
            state.setY(resource.getY());
            return state;
        }).toList();
        gameState.setResources(resourceStates);

        // Sauvegarder le marché
        MarketState marketState = new MarketState();
        marketState.setX(map.getMarket().getX());
        marketState.setY(map.getMarket().getY());
        gameState.setMarket(marketState);

        return gameState;
    }

}