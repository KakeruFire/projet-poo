package ui;

/**
 * Interface fonctionnelle pour gérer les clics sur un bouton.
 */
@FunctionalInterface
public interface ButtonClickListener {
    /**
     * Méthode appelée lorsqu'un bouton est cliqué.
     */
    void onClick();
}