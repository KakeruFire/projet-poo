
package Sprite ;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import ui.ResourceFactory;

public class RecipeBook {
    private static List<Recipe> recipes = new ArrayList<>();

    static {
        // Ajouter vos recettes ici
        recipes.add(new Recipe("Cake", "Blé", "Eggs"));
        recipes.add(new Recipe("Bread", "Avoine", "Water")) ;
        recipes.add(new Recipe("Sword", "Iron", "Saphir")) ;
        recipes.add(new Recipe("Sandwich", "Honey", "Bread"));
        recipes.add(new Recipe("Pancakes", "Eggs", "Milk")) ;
        recipes.add(new Recipe("PancakesPremium", "Pancakes", "Honey")) ;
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

    public static Resource craft(Resource res1, Resource res2) {
    if (res1 == null || res2 == null) {
        return null; // Aucune ressource sélectionnée
    }

    // Rechercher une recette correspondant aux deux ressources
    String resultName = findRecipe(res1.getName(), res2.getName());
    if (resultName != null) {
        // Si une recette est trouvée, créer la ressource correspondante
        return ResourceFactory.createResource(resultName); // Quantité initiale définie à 1
    }

    return null; // Aucune recette correspondante
}

}
