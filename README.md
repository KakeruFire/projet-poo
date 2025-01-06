# La ferme en folie
Ce projet est un jeu de farming dans lequel le joueur gère des ressources, utilise des machines pour automatiser certaines tâches, et interagit avec un marché pour acheter, vendre, ou fabriquer des objets. Le jeu propose une carte générée aléatoirement, un inventaire dynamique, et des mécaniques de collecte et de production.

## Fonctionnalités Principales
### 1. Début du jeu
Un écran d’accueil propose quatre options :
Lancer une nouvelle partie
Poursuivre une partie sauvegardée (non implémenté)
Accéder aux réglages (non implémenté)
Quitter le jeu
### 2. Gestion des ressources
Types de ressources : Produits d'animaux (Miel, Œufs, Lait), minerais (Métal, Rubis, Saphir, Pierre Légendaire), eau, poissons de rareté variable et ressources terrestres (Blé, Avoine, Champignons).
Caractéristiques : Chaque ressource a un type, une rareté, un prix d'achat/vente et un temps de récolte.
Collecte et production :
    Récoltez des ressources pour les stocker dans l'inventaire.
    Utilisez-les pour créer des objets complexes dans la section "Craft" du marché.
Marché :
    Acheter : Obtenez des ressources ou des machines avec la monnaie du jeu.
    Vendre : Transformez vos ressources en argent.
    Craft : Fabriquer de nouvelles ressources en fonction des recettes.
### 3. Machines
Type disponible : Récolteuses.
Fonctionnalités :
    Placement sur une case vide adjacente à une ressource.
    Configuration pour collecter automatiquement une ressource spécifique.
    Inventaire accessible pour transférer les ressources récoltées dans l'inventaire personnel.
### 4. Interactions du joueur
Déplacement :
    Utilisez les touches directionnelles ou cliquez sur une case pour vous déplacer.
    Algorithme de Dijkstra pour le déplacement intelligent.
Collecte de ressources :
    Récolte laborieuse : Nécessite une machine récolteuse (temps bloqué).
    Récolte instantanée : Ajout direct dans l’inventaire si le joueur est sur une case ressource.
Inventaire :
    Affiche les ressources collectées et les machines achetées.
    Permet de gérer les ressources pour le craft ou le commerce.
### 5. Marché
Le marché est divisé en trois sections :

Craft : Combinez deux ressources pour créer des objets selon les recettes disponibles :
    Eggs + Blé → Cake
    Water + Avoine → Bread
    Iron + Saphir → Sword
    Honey + Bread → Sandwich
    Eggs + Milk → Pancakes
    Pancakes + Honey → PancakesPremium
Vente :
    Vendez vos ressources disponibles à un tarif fixe.
    Récupérez de l’argent pour vos prochains achats.
Achat :
    Achetez des ressources de base ou des machines avec votre monnaie de départ (100 unités).

## Lancement :
Pour lancer le jeu, apres avoir bien extrait le fichier, il suffit de compiler le fichier GameManager situer dans src/main/core/GameManager avec javac puis de lancer GameManager.java dans le terminal.

## Contributeurs :
Marc Younan :
 Développement des machines et du marché.
 Création de la carte et de l'avatar.
Gestion des déplacements.
 Création des ressources et des recettes.
 Implémentation des méthodes de récolte.
 Conception de l'architecture du projet.
 Développement des fonctionnalités de craft, de vente et d'achat dans le marché.

Catherine Lin:

 Développement du menu principal.
 Conception de la classe Inventaire.
 Implémentation des classes Sprite et Button.