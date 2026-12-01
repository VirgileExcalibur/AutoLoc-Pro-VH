package clients;

public class Particulier extends Client{
    private boolean estAssurePlusUnAn;

    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }
}
