package ui;

import Sprite.Avatar;
import Sprite.Market;
import Sprite.Resource;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MarketUi extends JFrame {
    private JPanel mainPanel;
    private JPanel inventoryPanel;
    private JPanel sellPanel;
    private JPanel buyPanel;

    private CardLayout cardLayout;
    private JLabel moneyLabel;

    private int money;
    private List<Resource> resources;

    public MarketUi(Avatar avatar, Market market, List<Resource> resources) {
        super("Market");

        setUndecorated(true);

        this.money = avatar.getMoney();
        this.resources = resources;

        // Configuration de la fenêtre principale
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialisation des panneaux principaux
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);

        inventoryPanel = createInventoryPanel();
        sellPanel = createSimplePanel("Sell Section");
        buyPanel = createSimplePanel("Buy Section");

        mainPanel.add(inventoryPanel, "Inventory");
        mainPanel.add(sellPanel, "Sell");
        mainPanel.add(buyPanel, "Buy");

        // Ajouter un panneau supérieur avec des boutons de navigation
        JPanel headerPanel = createHeaderPanel(market);

        // Ajouter le panneau principal et l'en-tête
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(headerPanel, BorderLayout.NORTH);
        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel(Market market) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 150, 255));

        JLabel titleLabel = new JLabel("Market", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        moneyLabel = new JLabel("Coins: " + money, SwingConstants.LEFT);
        moneyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        moneyLabel.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JButton inventoryButton = new JButton("Inventory");
        JButton sellButton = new JButton("Sell");
        JButton buyButton = new JButton("Store");
        JButton closeButton = new JButton("Close");

        inventoryButton.addActionListener(e -> cardLayout.show(mainPanel, "Inventory"));
        sellButton.addActionListener(e -> cardLayout.show(mainPanel, "Sell"));
        buyButton.addActionListener(e -> cardLayout.show(mainPanel, "Buy"));
        closeButton.addActionListener(e -> market.closeMarket());

        buttonPanel.add(inventoryButton);
        buttonPanel.add(sellButton);
        buttonPanel.add(buyButton);
        buttonPanel.add(closeButton);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(moneyLabel, BorderLayout.WEST);
        headerPanel.add(buttonPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Your Inventory", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 4, 10, 10)); // 4 colonnes

        for (Resource resource : resources) {
            JPanel resourcePanel = new JPanel();
            resourcePanel.setLayout(new BorderLayout());
            resourcePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            JLabel imageLabel = new JLabel(new ImageIcon(resource.getImage()));
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);

            resourcePanel.add(imageLabel, BorderLayout.CENTER);
            resourcePanel.add(nameLabel, BorderLayout.SOUTH);

            gridPanel.add(resourcePanel);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSimplePanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.CENTER);

        return panel;
    }

    public void updateMoney(int newMoney) {
        this.money = newMoney;
        moneyLabel.setText("Coins: " + money);
    }
}
