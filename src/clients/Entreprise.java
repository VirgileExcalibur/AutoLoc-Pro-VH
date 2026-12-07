package clients;

public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    public Entreprise(){
        super();
        System.out.println("Entreprise : Constructeur par défaut appelé");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Entreprise : Constructeur d'initialisation appelé");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    public Entreprise(Entreprise e){
        super(e);
        System.out.println("Entreprise : Constructeur de copie appelé");
        this.raisonSociale = e.raisonSociale;
        this.siret = e.siret;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }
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
