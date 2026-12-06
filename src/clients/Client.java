package clients;

public class Client {
    private static int compteurClients;

    private String nom, prenom, numeroPermis, telephone;
    private int anneeNaissance;

    public Client(){
        System.out.println("Constructeur par défaut appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance){
        System.out.println("Constructeur d'initialisation");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

    public Client(Client c){
        System.out.println("Constructeur de copie");
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;
        compteurClients++;
    }

    public int calculerAge(int anneeCourante){
        return anneeCourante - anneeNaissance;
    }

    public String getNom(){
        return this.nom;
    }

    public String getPrenom(){
        return this.prenom;
    }

    public String getNumeroPermis(){
        return this.numeroPermis;
    }

    public String getTelephone(){
        return this.telephone;
    }

    public int getAnneeNaissance(){
        return this.anneeNaissance;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public void setPrenom(String prenom){
        this.prenom = prenom;
    }

    public void setNumeroPermis(String numeroPermis){
        this.numeroPermis = numeroPermis;
    }

    public void setTelephone(String telephone){
        this.telephone = telephone;
    }

    public void setAnneeNaissance(int anneeNaissance){
        if (anneeNaissance >= 0){
            this.anneeNaissance = anneeNaissance;
            return;
        }
        System.out.println("Année de naissance négative, annulation.");
    }

    public static int getCompteurClients(){
        return compteurClients;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public String toString(){
        return String.format("Nom : %s, Prenom : %s, Numéro Permis : %s, année de naissance : %d",
                nom, prenom, numeroPermis, anneeNaissance);
    }

    @Override
    public int hashCode(){
        return numeroPermis.hashCode();
    }

    public double calculerRemise() {
        return 0.0;
    }
}
