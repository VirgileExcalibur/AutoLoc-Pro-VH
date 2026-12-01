package vehicules;

public class Voiture extends Vehicule{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture(String immatriculation, String marque, String modele, double tarif, int nombrePlaces, String typeCarburant, boolean boiteAutomatique){
        super(immatriculation, marque, modele, tarif);
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
        this.boiteAutomatique = boiteAutomatique;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d %s %s", nombrePlaces, typeCarburant, boiteAutomatique);
    }
}
