package clients;

/**
 * Désigne un Client, avec les informations de base qu'une personne et une Entreprise peuvent avoir (Raison Sociale, Siret).
 * Fille de Client.
 */
public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    /**
     * Constructeur par défaut pour Entreprise.
     */
    public Entreprise(){
        super();
        System.out.println("Entreprise : Constructeur par défaut appelé");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    /**
     * Contructeur par défaut pour Entreprise.
     *
     * @param nom nom de la personne qui détient l'Entreprise.
     * @param prenom prenom de la personne qui détient l'Entreprise.
     * @param numeroPermis numéro de permis de la personne qui détient l'Entreprise.
     * @param telephone numéro de téléphone de la personne qui détient l'Entreprise.
     * @param anneeNaissance année de naissance de la personne qui détient l'Entreprise.
     * @param raisonSociale raison sociale de l'Entreprise.
     * @param siret numéro de siret de l'Entreprise.
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Entreprise : Constructeur d'initialisation appelé");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    /**
     * Constructeur de copie pour Entreprise.
     *
     * @param e Entreprise à copier.
     */
    public Entreprise(Entreprise e){
        super(e);
        System.out.println("Entreprise : Constructeur de copie appelé");
        this.raisonSociale = e.raisonSociale;
        this.siret = e.siret;
    }

    /**
     * Renvoie la raison sociale de l'Entreprise.
     * @return raison sociale.
     */
    public String getRaisonSociale() {
        return raisonSociale;
    }

    /**
     * Renvoie le siret de l'Entreprise.
     *
     * @return siret.
     */
    public String getSiret() {
        return siret;
    }

    @Override
    public double calculerRemise() {
        return 0.10;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %s - %s", raisonSociale, siret);
    }
}
