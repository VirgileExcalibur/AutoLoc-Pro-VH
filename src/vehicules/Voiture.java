package vehicules;

public class Voiture extends Vehicule{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    public Voiture(String immatriculation, String marque, String modele, double tarif, int nombrePlaces, String typeCarburant, boolean boiteAutomatique){
        super(immatriculation, marque, modele, tarif);
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
        this.boiteAutomatique = boiteAutomatique;
    }

    public int getNombrePlaces(){
        return this.nombrePlaces;
    }

    public String getTypeCarburant(){
        return this.typeCarburant;
    }

    public boolean isBoiteAutomatique(){
        return this.boiteAutomatique;
    }

    public void setNombrePlaces(int nombrePlaces){
        this.nombrePlaces = nombrePlaces;
    }

    public void setTypeCarburant(String typeCarburant){
        this.typeCarburant = typeCarburant;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique){
        this.boiteAutomatique = boiteAutomatique;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d %s %s", nombrePlaces, typeCarburant, boiteAutomatique ? "Automatique" : "Manuelle");
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        if (nbJours >= 7){
            return (getTarifJournalier() * nbJours) * 0.9;
        }
        return getTarifJournalier() * nbJours;
    }

    @Override
    public String getCategorie(){
        return "Voiture";
    }
}
