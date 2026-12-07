package clients;

/**
 * Désigne un Particulier, avec les informations de base qu'une personne peut avoir.
 * Fille de Client.
 */

public class Particulier extends Client{
    private boolean estAssurePlusUnAn;

    /**
     * Constructeur par défaut pour Particulier
     */
    public Particulier(){
        super();
        System.out.println("Particulier : Constructeur par défaut appelé");;
        this.estAssurePlusUnAn = false;
    }

    /**
     * Constructeur paramétré pour Particulier
     *
     * @param nom nom du Particulier.
     * @param prenom prénom du Particulier.
     * @param numeroPermis numéro de permis du Particulier.
     * @param telephone numéro de téléphone du Particulier.
     * @param anneeNaissance année de naissance du Particulier.
     * @param estAssurePlusUnAn désigne si le Particulier est assuré depuis plus d'un an.
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Particulier : Constructeur d'initialisation appelé");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Constructeur de copie pour Particulier.
     *
     * @param p Particulier à copier.
     */
    public Particulier(Particulier p){
        super(p);
        System.out.println("Particulier : Constructeur de copie appelé");
        this.estAssurePlusUnAn = p.estAssurePlusUnAn;
    }

    /**
     * Renvoie si le Particulier est assuré depuis plus d'un an.
     *
     * @return  true si oui, si non false.
     */
    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %s ", estAssurePlusUnAn ? "Est assuré depuis plus d'un an" : "N'est pas assuré depuis plus d'un an");
    }
}
