
package Sprite ;

public class Recipe {
    private String result; // Nom de la ressource résultante
    private String resource1;
    private String resource2;

    public Recipe(String result, String resource1, String resource2) {
        this.result = result;
        this.resource1 = resource1;
        this.resource2 = resource2;
    }

    public boolean matches(String res1, String res2) {
        return (res1.equals(resource1) && res2.equals(resource2)) || 
               (res1.equals(resource2) && res2.equals(resource1));
    }

    public String getResult() {
        return result;
    }
}
