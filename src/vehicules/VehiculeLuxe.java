package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture{
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immatriculation, String marque, String modele, double tarif, int nombrePlaces, String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele, tarif, nombrePlaces, typeCarburant, boiteAutomatique);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %s %s", chauffeurInclus ? "INCLUS" : "NON INCLUS", Arrays.toString(options));
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        if (chauffeurInclus){
            return (getTarifJournalier() * nbJours) * 0.9 + (80 * nbJours);
        }
        return (getTarifJournalier() * nbJours * 0.9);
    }

    @Override
    public String getCategorie(){
        return "VehiculeLuxe";
    }

}
