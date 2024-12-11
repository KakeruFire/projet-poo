public class GameManager {
    public static void main(String[] args) {
        //J'ai du creer une classe Hero temporaire pour l'affichage de la fenetre
        Hero hero = new Hero("John", 100, 50); // Exemple d'initialisation
        GameWindow window = new GameWindow(hero);
        window.start();
    }
}
