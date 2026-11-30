public class CampagnePub {
  String id;
  String nomClient;
  double budgetBase;
  String typeMedia;
  boolean estActive;

  // getters et setters
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }
  public String getNomClient() {
    return nomClient;
  }
  public void setNomClient(String nomClient) {
    this.nomClient = nomClient;
  }
  public double getBudgetBase() {
    return budgetBase;
  }
  public void setBudgetBase(double budgetBase) {
    if (budgetBase <= 0) {
      System.out.println("Attention : le budget de base doit être strictement positif. Le budget a été fixé à 100.0 DT par défaut.");
      this.budgetBase = 100.0;
    } else {
      this.budgetBase = budgetBase;
    }
  }
  public String getTypeMedia() {
    return typeMedia;
  }
  public void setTypeMedia(String typeMedia) {
    this.typeMedia = typeMedia;
  }
  public boolean isEstActive() {
    return estActive;
  }
  public void setEstActive(boolean estActive) {
    this.estActive = estActive;
  }
  // Constructeurs 
  // Constructeur 1 (complet)
  public CampagnePub(String id, String nomClient, double budgetBase, String typeMedia) {
    this.id = id;
    this.nomClient = nomClient;
    setBudgetBase(budgetBase);
    this.typeMedia = typeMedia;
    this.estActive = true;
  }
  //Constructeur 2 (raccourci / chaînage)
  public CampagnePub(String id, String nomClient) {
    this(id, nomClient, 200.0, "Social");
  }
  //méthode calculerCoutTotal()
  public double calculerCoutTotal() {
    double tauxMajoration;
    switch (typeMedia) {
      case "Social":
        tauxMajoration = 1.15;
        break;
      case "Search":
        tauxMajoration = 1.20;
        break;
      case "Display":
        tauxMajoration = 1.10;
        break;
      default:
        tauxMajoration = 1.05;
        break;
    }
    return budgetBase * tauxMajoration;
  }
  //méthode afficher()
  public void afficher() {
    System.out.println("ID: " + id + ", Client: " + nomClient + ", Média: " + typeMedia + ", Budget de base: " + budgetBase + ", Coût total: " + calculerCoutTotal() + ", État: " + (estActive ? "Active" : "Inactive"));
  }
  
}
