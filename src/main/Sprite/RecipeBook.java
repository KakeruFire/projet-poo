package Sprite;

import java.util.ArrayList;
import java.util.List;

public class RecipeBook {
    private static List<Recipe> recipes = new ArrayList<>();

    static {
        // Initialisation des recettes disponibles
        addRecipe("Cake", "Blé", "Poule");
        addRecipe("Bread", "Flour", "Water");
        addRecipe("Potion", "Herbs", "Water");
        // Ajoutez d'autres recettes ici
    }

    /**
     * Ajoute une nouvelle recette au livre de recettes.
     *
     * @param result     Nom de la ressource résultante.
     * @param resource1  Nom de la première ressource.
     * @param resource2  Nom de la deuxième ressource.
     */
    public static void addRecipe(String result, String resource1, String resource2) {
        recipes.add(new Recipe(result, resource1, resource2));
    }

    /**
     * Trouve une recette correspondant à deux ressources.
     *
     * @param res1 Nom de la première ressource.
     * @param res2 Nom de la deuxième ressource.
     * @return Le nom de la ressource résultante ou null si aucune recette ne correspond.
     */
    public static String findRecipe(String res1, String res2) {
        System.out.println("Recherche de recette ...") ;
        for (Recipe recipe : recipes) {
            if (recipe.matches(res1, res2)) {
                return recipe.getResult();
            }
        }
        return null; // Pas de recette trouvée
    }

    /**
     * Retourne toutes les recettes disponibles.
     *
     * @return Liste des recettes.
     */
    public static List<Recipe> getAllRecipes() {
        return new ArrayList<>(recipes);
    }
}
