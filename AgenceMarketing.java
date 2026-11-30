public class AgenceMarketing {
  private String nomAgence;
  private CampagnePub[] catalogue;
  private int nbCampagnes;

  //Constructeur
  public AgenceMarketing(String nomAgence, int capaciteMax) {
    this.nomAgence = nomAgence;
    this.catalogue = new CampagnePub[capaciteMax];
    this.nbCampagnes = 0;
  }
  //methode ajouterCampagne()
  public boolean ajouterCampagne(CampagnePub c) {
    if (nbCampagnes < catalogue.length) {
      catalogue[nbCampagnes] = c;
      nbCampagnes++;
      return true;
    } else {
      System.out.println("Erreur : le catalogue est plein. Impossible d'ajouter la campagne.");
      return false;
    }
  }
  //methode rechercherPremiereInactive()
  public CampagnePub rechercherPremiereInactive() {
    int i = 0;
    while (i < nbCampagnes) {
      if (!catalogue[i].isEstActive()) {
        return catalogue[i];
      }
      i++;
    }
    return null;
  }
  //methode compterCampagnesJusquauPlafond()
  public int compterCampagnesJusquauPlafond(double plafondTotal) {
    double cumul = 0.0;
    int i = 0;
    do {
      if (i < nbCampagnes) {
        cumul += catalogue[i].calculerCoutTotal();
        i++;
      } else {
        break;
      }
    } while (cumul <= plafondTotal);
    return i - 1;
  }
  //methode afficherToutesLesCampagnes()
  public void afficherToutesLesCampagnes() {
    for (int i = 0; i < nbCampagnes; i++) {
      catalogue[i].afficher();
    }
  }
}
