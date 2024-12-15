package Sprite;

public class Factory extends Machine{
    private int productionTime;
    private int timeLeft;

    public Factory(int capacity, int productionTime, int x, int y, int width, int height){
        super("Factory", capacity, x, y, width, height);
        this.productionTime = productionTime;
        this.timeLeft = 0;
    }

    @Override
    public void fonctionner(){
        if (timeLeft > 0){
            timeLeft--;
            System.out.println("Produc en cours");
            return;
        }

        /*
         * Si on peut produire le machin, on met les ressources dans la machine
         * Et le timeLeft devient productionTime
         * Sinon on a pas assez d'ingrédients donc pas produisable
         */
    }
}
