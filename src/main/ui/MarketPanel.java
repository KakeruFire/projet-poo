package ui ;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MarketPanel extends JPanel {
    private JLabel moneyLabel;
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JButton inventoryButton, sellButton, buyButton, closeButton;

    public MarketPanel(int initialMoney) {
        setLayout(new BorderLayout());

        // Haut : Barre d'information
        JPanel topPanel = new JPanel(new BorderLayout());
        moneyLabel = new JLabel("Argent: " + initialMoney);
        closeButton = new JButton("X");
        closeButton.addActionListener(e -> System.exit(0)); // Bouton de fermeture (peut être ajusté)
        topPanel.add(moneyLabel, BorderLayout.WEST);
        topPanel.add(closeButton, BorderLayout.EAST);

        // Gauche : Navigation
        JPanel navPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        inventoryButton = new JButton("Inventaire");
        sellButton = new JButton("Vente");
        buyButton = new JButton("Achat");

        navPanel.add(inventoryButton);
        navPanel.add(sellButton);
        navPanel.add(buyButton);

        // Centre : Contenu dynamique
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        // Ajouter les sections (panneaux spécifiques)
        contentPanel.add(createInventoryPanel(), "inventory");
        contentPanel.add(createSellPanel(), "sell");
        contentPanel.add(createBuyPanel(), "buy");

        // Action des boutons de navigation
        inventoryButton.addActionListener(e -> cardLayout.show(contentPanel, "inventory"));
        sellButton.addActionListener(e -> cardLayout.show(contentPanel, "sell"));
        buyButton.addActionListener(e -> cardLayout.show(contentPanel, "buy"));

        // Ajouter les panels à la fenêtre principale
        add(topPanel, BorderLayout.NORTH);
        add(navPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Inventaire : Liste des ressources ici"));
        return panel;
    }

    private JPanel createSellPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Vente : Interface pour vendre des ressources ici"));
        return panel;
    }

    private JPanel createBuyPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Achat : Interface pour acheter des ressources ici"));
        return panel;
    }

    public void updateMoney(int newAmount) {
        moneyLabel.setText("Argent: " + newAmount);
    }
}
