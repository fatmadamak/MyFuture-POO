public class MainTest {
  // Méthode main pour tester les classes CampagnePub et AgenceMarketing (toutes les méthodes présentes dans les classes sont testées)
  public static void main(String[] args) {
    // Création d'une agence marketing avec une capacité maximale de 2 campagnes
    AgenceMarketing agence = new AgenceMarketing("Agence XYZ", 2);

    // Création de plusieurs campagnes publicitaires
    CampagnePub campagne1 = new CampagnePub("C001", "Client A", 500.0, "TV");
    CampagnePub campagne2 = new CampagnePub("C002", "Client B", 300.0, "Instagram");

    // Ajout des campagnes à l'agence marketing
    agence.ajouterCampagne(campagne1);
    agence.ajouterCampagne(campagne2);

    // Affichage de toutes les campagnes
    System.out.println("Toutes les campagnes :");
    agence.afficherToutesLesCampagnes();

    // Recherche de la première campagne inactive
    CampagnePub premiereInactive = agence.rechercherPremiereInactive();
    if (premiereInactive != null) {
      System.out.println("\nPremière campagne inactive :");
      premiereInactive.afficher();
    } else {
      System.out.println("\nAucune campagne inactive trouvée.");
    }

    // Comptage des campagnes jusqu'à un plafond total
    double plafondTotal = 1500.0;
    int nbCampagnesJusquauPlafond = agence.compterCampagnesJusquauPlafond(plafondTotal);
    System.out.println("\nNombre de campagnes jusqu'au plafond de " + plafondTotal + " DT : " + nbCampagnesJusquauPlafond);
    // Test de la méthode setBudgetBase avec un budget négatif
    System.out.println("\nTest de la méthode setBudgetBase avec un budget négatif :");
    CampagnePub campagne3 = new CampagnePub("C003", "Client C", -100.0, "Search");
    campagne3.afficher();
  }
}
