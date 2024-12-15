package Sprite;

public class Collector extends Machine {
    private String ressource;

    public Collector(String ressource, int capacity, int x, int y, int width, int height){
        super("Collector", capacity, x, y, width, height);
        this.ressource = ressource;
    }

    @Override
    public void fonctionner(){
        // if assez de place dans l'inventaire
        System.out.println("Récolte + 1 " + ressource);
        // sinon on fait rien, on affiche un message qui dit qu'on est plein
    }
}
