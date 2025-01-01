
package Sprite ;

import java.util.ArrayList;
import java.util.List;

import ui.ResourceFactory;

public class RecipeManager {
    private static List<Recipe> recipes = new ArrayList<>();

    static {
        // Ajouter vos recettes ici
        recipes.add(new Recipe("Cake", "Flour", "Eggs"));
    }

    public static String findRecipe(String res1, String res2) {
        for (Recipe recipe : recipes) {
            if (recipe.matches(res1, res2)) {
                return recipe.getResult();
            }
        }
        return null; // Pas de recette trouvée
    }

    public static Resource craft(Resource res1, Resource res2) {
    if (res1 == null || res2 == null) {
        return null; // Aucune ressource sélectionnée
    }

    // Rechercher une recette correspondant aux deux ressources
    String resultName = RecipeBook.findRecipe(res1.getName(), res2.getName());
    if (resultName != null) {
        // Si une recette est trouvée, créer la ressource correspondante
        return ResourceFactory.createResource(resultName); // Quantité initiale définie à 1
    }

    return null; // Aucune recette correspondante
}

}
