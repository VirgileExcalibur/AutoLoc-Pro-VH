package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture{
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(){
        super();
        System.out.println("VehiculeLuxe : Constructeur par défaut appelé");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    public VehiculeLuxe(String immatriculation, String marque, String modele, double tarif, int nombrePlaces, String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele, tarif, nombrePlaces, typeCarburant, boiteAutomatique);
        System.out.println("VehiculeLuxe : Constructeur d'initialisation appelé");
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    public VehiculeLuxe(VehiculeLuxe v){
        super(v);
        System.out.println("VehiculeLuxe : Constructeur de copie");
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
    }

    public boolean isChauffeurInclus(){
        return this.chauffeurInclus;
    }

    public String[] getOptions(){
        return this.options;
    }

    public void setChauffeurInclus(boolean chauffeurInclus){
        this.chauffeurInclus = chauffeurInclus;
    }

    public void setOptions(String[] options){
        this.options = options;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - Chauffeur %s - Option(s) : %s", chauffeurInclus ? "Inclus" : "Non Inclus", Arrays.toString(options));
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        double tarif = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus){
            tarif += 80 * nbJours;
        }
        return tarif;
    }

    @Override
    public String getCategorie(){
        return "VehiculeLuxe";
    }

}
