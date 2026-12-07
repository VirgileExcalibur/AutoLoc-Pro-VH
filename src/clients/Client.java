package clients;

/**
 * Désigne un Client, avec les informations de base qu'une personne peut avoir.
 */
public class Client {
    private static int compteurClients;

    private String nom, prenom, numeroPermis, telephone;
    private int anneeNaissance;

    /**
     * Constructeur par défaut pour Client.
     */
    public Client(){
        System.out.println("Client : Constructeur par défaut appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }

    /**
     * Constructeur paramétré pour Client.
     *
     * @param nom nom du Client.
     * @param prenom prenom du Client.
     * @param numeroPermis numéro de permis du Client.
     * @param telephone numéro de téléphone du Client.
     * @param anneeNaissance année de naissance du Client.
     */
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance){
        System.out.println("Client : Constructeur d'initialisation appelé");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

    /**
     * Constructeur de copie pour Client.
     *
     * @param c Client à copier.
     */
    public Client(Client c){
        System.out.println("Client : Constructeur de copie appelé");
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;
        compteurClients++;
    }

    /**
     * Calcule l'âge du Client à partie de l'année courante.
     *
     * @param anneeCourante année courante.
     * @return année courante moins l'année de naissance du Client
     */
    public int calculerAge(int anneeCourante){
        return anneeCourante - anneeNaissance;
    }

    /**
     * Renvoie le nom du client.
     *
     * @return nom.
     */
    public String getNom(){
        return this.nom;
    }

    /**
     * Renvoie le prénom du Client.
     *
     * @return prénom.
     */
    public String getPrenom(){
        return this.prenom;
    }

    /**
     * Renvoie le numéro de permis du Client.
     *
     * @return numéro de permis.
     */
    public String getNumeroPermis(){
        return this.numeroPermis;
    }

    /**
     * Renvoie le numéro de téléphone du Client.
     *
     * @return numéro de téléphone.
     */
    public String getTelephone(){
        return this.telephone;
    }

    /**
     * Renvoie l'année de naissance du Client.
     *
     * @return année de naissance.
     */
    public int getAnneeNaissance(){
        return this.anneeNaissance;
    }

    /**
     * Définit le nom du Client.
     *
     * @param nom nom du Client.
     */
    public void setNom(String nom){
        this.nom = nom;
    }

    /**
     * Définit le prénom du Client.
     *
     * @param prenom prénom du Client.
     */
    public void setPrenom(String prenom){
        this.prenom = prenom;
    }

    /**
     * Définit le numéro de téléphone du Client.
     *
     * @param telephone numéro de téléphone.
     */
    public void setTelephone(String telephone){
        this.telephone = telephone;
    }

    /**
     * Définit l'année de naissance du Client.
     *
     * @param anneeNaissance année de naissance du Client (doit être positif)
     */
    public void setAnneeNaissance(int anneeNaissance){
        if (anneeNaissance >= 0){
            this.anneeNaissance = anneeNaissance;
            return;
        }
        System.out.println("Année de naissance négative, annulation.");
    }

    /**
     * Renvoie le compteur global des Clients.
     *
     * @return compteur Clients.
     */
    public static int getCompteurClients(){
        return compteurClients;
    }

    /**
     * Vérifie si un client est le même avec celui comparé.
     *
     * @param obj   l'objet avec lequel on compare.
     * @return  true si oui, si non false (compare le numéro de permis).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    /**
     * Renvoie les informations du Client.
     *
     * @return String des informations du Client.
     */
    @Override
    public String toString(){
        return String.format("Nom : %s, Prenom : %s, Numéro Permis : %s, année de naissance : %d",
                nom, prenom, numeroPermis, anneeNaissance);
    }

    /**
     * Renvoie le hashCode du Client, à partir du numéro de permis.
     *
     * @return le hashCode.
     */
    @Override
    public int hashCode(){
        return numeroPermis.hashCode();
    }

    /**
     * Renvoie la remise du Client.
     *
     * @return remise.
     */
    public double calculerRemise() {
        return 0.0;
    }
}
