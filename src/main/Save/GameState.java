package Save;

import java.util.ArrayList;

public class GameState {
    private AvatarState avatar;
    private ArrayList<ResourceState> resources;
    // private ArrayList<MachineState> machines;
    private MarketState market;

    public GameState(AvatarState a, MarketState m, ArrayList<ResourceState> r){
        this.avatar = a;
        this.market = m;
        this.resources = r;
    }

    public GameState(){
        this.avatar = null;
        this.market = null;
        this.resources = new ArrayList<ResourceState>();
    }

    // * Getters et setters
    public AvatarState getAvatar() {
        return avatar;
    }

    public void setAvatar(AvatarState avatar) {
        this.avatar = avatar;
    }

    public ArrayList<ResourceState> getResources() {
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
}