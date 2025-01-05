package Save;

import java.util.ArrayList;

/**
 * La classe GameState représente l'état global d'une partie,
 * incluant l'avatar, les ressources, et le marché.
 * 
 * @version 1.0
 */
public class GameState {
    private AvatarState avatar;
    private ArrayList<ResourceState> resources;
    // private ArrayList<MachineState> machines;
    private MarketState market;

    /**
     * Crée une instance de GameState avec des données initialisées.
     *
     * @param a l'état de l'avatar AvatarState.
     * @param m l'état du marché MarketState.
     * @param r une liste d'états de ressources ArrayList<ResourceState>.
     */
    public GameState(AvatarState a, MarketState m, ArrayList<ResourceState> r){
        this.avatar = a;
        this.market = m;
        this.resources = r;
    }

    /**
     * Crée une instance vide de GameState avec des valeurs par défaut.
     */
    public GameState(){
        this.avatar = null;
        this.market = null;
        this.resources = new ArrayList<ResourceState>();
    }

    // * Getters et setters
    /**
     * Retourne l'état de l'avatar.
     *
     * @return un objet AvatarState.
     */
    public AvatarState getAvatar() {
        return avatar;
    }

    /**
     * Définit l'état de l'avatar.
     *
     * @param avatar un objet AvatarState.
     */
    public void setAvatar(AvatarState avatar) {
        this.avatar = avatar;
    }

    /**
     * Retourne la liste des états de ressources.
     *
     * @return une ArrayList<ResourceState>.
     */
    public ArrayList<ResourceState> getResources() {
        return resources;
    }

    /**
     * Définit la liste des états de ressources.
     *
     * @param resources une ArrayList<ResourceState>.
     */
    public void setResources(ArrayList<ResourceState> resources) {
        this.resources = resources;
    }

    /**
     * Retourne l'état du marché.
     *
     * @return un objet MarketState.
     */
    public MarketState getMarket() {
        return market;
    }

    /**
     * Définit l'état du marché.
     *
     * @param market un objet MarketState.
     */
    public void setMarket(MarketState market) {
        this.market = market;
    }
}