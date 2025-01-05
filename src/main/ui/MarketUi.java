package ui;

import Sprite.Avatar;
import Sprite.Market;
import Sprite.Resource;
import Sprite.Collector;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MarketUi extends JFrame {
    private JPanel mainPanel;
    private JPanel craftPanel;

    private CraftingPanelManager craftingPanel; 
    private SellingPanelManager sellingPanel; 
    private BuyingPanelManager buyingPanel ;
    private JPanel sellPanel;
    private JPanel buyPanel;

    private CardLayout cardLayout;
    private JLabel moneyLabel;

    private List<Resource> resources;
    private Inventory inventory ;
    private final Avatar avatar ;

    public MarketUi(Avatar avatar, Market market, List<Resource> resources) {
        super("Market");
        this.avatar = avatar ;
        setUndecorated(true);
        this.inventory = avatar.getInventory() ;
        System.out.println("Resources loaded: " + resources.size());
    
        // Configuration de la fenêtre principale
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    
        // Initialisation des panneaux principaux
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);
        this.craftingPanel = new CraftingPanelManager(inventory,this);
        this.sellingPanel = new SellingPanelManager(inventory, avatar,this) ;
        this.buyingPanel = new BuyingPanelManager(avatar,inventory,this) ;
    
        craftPanel = craftingPanel.createCraftPanel();
        sellPanel = sellingPanel.createSellingPanel() ;
        buyPanel = buyingPanel.createBuyPanel(); // Associer la méthode correcte
    
        mainPanel.add(craftPanel, "Craft");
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

        moneyLabel = new JLabel("Coins: " + avatar.getMoney(), SwingConstants.LEFT);
        moneyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        moneyLabel.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JButton crafButton = new JButton("Craft");
        JButton sellButton = new JButton("Sell");
        JButton buyButton = new JButton("Store");
        JButton closeButton = new JButton("Close");

        crafButton.addActionListener(e -> cardLayout.show(mainPanel, "Craft"));
        sellButton.addActionListener(e -> cardLayout.show(mainPanel, "Sell"));
        buyButton.addActionListener(e -> cardLayout.show(mainPanel, "Buy"));
        closeButton.addActionListener(e -> {market.closeMarket() ; 
                                            dispose();
                                            });

        buttonPanel.add(crafButton);
        buttonPanel.add(sellButton);
        buttonPanel.add(buyButton);
        buttonPanel.add(closeButton);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(moneyLabel, BorderLayout.WEST);
        headerPanel.add(buttonPanel, BorderLayout.EAST);

        return headerPanel;
    }

    public void updateMoney() {
        moneyLabel.setText("Coins: " + avatar.getMoney());
    }

    public void refreshPanel(){
        this.craftingPanel.refreshCraftingPanel();
        this.sellingPanel.refreshSellingPanel();
    }
        
}
