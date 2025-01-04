package ui ;

import Sprite.Resource;
import Sprite.ResourceType.*;

import java.util.ArrayList;
import java.util.List;

public class ResourceFactory {

    public static List<Resource> getAllResources() {
        List<Resource> resources = new ArrayList<>();
        // Ajout des Animaux au marche
            resources.add(new Cow());
            resources.add(new Chicken());
            resources.add(new Bee()) ;

        // Ajout des elements de la Terre au marche
            resources.add(new Ble());
            resources.add(new Avoine());
            resources.add(new Mushrooms()) ;

        // Ajout des minerais au marche 
            resources.add(new PierreLegendaire());
            resources.add(new Rubis());
            resources.add(new Saphir()) ;

        // Ajout des poissons du ruisseau au marche 
            resources.add(new PoissonCommun());
            resources.add(new PoissonRare());
            resources.add(new PoissonLegendaire()) ;
            resources.add(new Water()) ;

        System.out.println("Nombre de ressources ajoutées : " + resources.size());
        return resources;
    }

    public static Resource createResource(String name) {
        switch (name) {
            // Ressources de type Animaux
            case "Cake":
                return new Bee();
            case "Chicken":
                return new Chicken();
            case "Bee":
                return new Bee();
            case "Bread" :
                return new Bread() ;
    
            // Ressources de la Terre
            case "Ble":
                return new Ble();
            case "Avoine":
                return new Avoine();
            case "Mushrooms":
                return new Mushrooms();
    
            // Ressources de type Minerai
            case "PierreLegendaire":
                return new PierreLegendaire();
            case "Rubis":
                return new Rubis();
            case "Saphir":
                return new Saphir();
    
            // Ressources de type Poisson
            case "PoissonCommun":
                return new PoissonCommun();
            case "PoissonRare":
                return new PoissonRare();
            case "PoissonLegendaire":
                return new PoissonLegendaire();
    
            default:
                throw new IllegalArgumentException("Resource not recognized: " + name);
        }
    }
    
    
}
