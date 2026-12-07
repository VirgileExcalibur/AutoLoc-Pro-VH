package clients;

public class Particulier extends Client{
    private boolean estAssurePlusUnAn;

    public Particulier(){
        super();
        System.out.println("Particulier : Constructeur par défaut appelé");;
        this.estAssurePlusUnAn = false;
    }

    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Particulier : Constructeur d'initialisation appelé");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    public Particulier(Particulier p){
        super(p);
        System.out.println("Particulier : Constructeur de copie appelé");
        this.estAssurePlusUnAn = p.estAssurePlusUnAn;
    }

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
