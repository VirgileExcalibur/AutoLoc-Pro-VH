package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Vehicule{
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immatriculation, String marque, String modele, double tarif, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele, tarif);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %s %s", chauffeurInclus ? "INCLUS" : "NON INCLUS", Arrays.toString(options));
    }
}
