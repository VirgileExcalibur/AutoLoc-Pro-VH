package vehicules;

import java.util.Arrays;

/**
 * Représente un Vehicule de Luxe de l'agence, avec tous les comportements et caractéristiques de Vehicule et de Voiture.
 * Fille de Voiture.
 */
public class VehiculeLuxe extends Voiture{
    private boolean chauffeurInclus;
    private String[] options;

    /**
     * Constructeur par défaut pour VehiculeLuxe.
     */
    public VehiculeLuxe(){
        super();
        System.out.println("VehiculeLuxe : Constructeur par défaut appelé");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    /**
     * Constructeur paramétré pour VehiculeLuxe.
     *
     * @param immatriculation immatriculation du VehiculeLuxe.
     * @param marque marque du VehiculeLuxe.
     * @param modele modele du VehiculeLuxe.
     * @param tarif tarif du VehiculeLuxe.
     * @param nombrePlaces nombre de places du VehiculeLuxe.
     * @param typeCarburant type de carburant du VehiculeLuxe.
     * @param boiteAutomatique définit si la boîte de vitesses du VehiculeLuxe est automatique.
     * @param chauffeurInclus définit si un chauffeur est inclus dans VehiculeLuxe.
     * @param options liste définissant les options du VehiculeLuxe.
     */
    public VehiculeLuxe(String immatriculation, String marque, String modele, double tarif, int nombrePlaces, String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele, tarif, nombrePlaces, typeCarburant, boiteAutomatique);
        System.out.println("VehiculeLuxe : Constructeur d'initialisation appelé");
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    /**
     * Constructeur de copie pour VehiculeLuxe.
     *
     * @param v VehiculeLuxe à copier.
     */
    public VehiculeLuxe(VehiculeLuxe v){
        super(v);
        System.out.println("VehiculeLuxe : Constructeur de copie");
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
    }

    /**
     * Renvoie si le chauffeur est inclus.
     *
     * @return true si oui, si non false.
     */
    public boolean isChauffeurInclus(){
        return this.chauffeurInclus;
    }

    /**
     * Renvoie les options du VehiculeLuxe.
     *
     * @return liste String des options.
     */
    public String[] getOptions(){
        return this.options;
    }

    /**
     * Définit si un chauffeur est inclus.
     *
     * @param chauffeurInclus booleen definissant si le chauffeur est inclus.
     */
    public void setChauffeurInclus(boolean chauffeurInclus){
        this.chauffeurInclus = chauffeurInclus;
    }

    /**
     * Définit les options d'un VehiculeLuxe
     *
     * @param options Liste String des options.
     */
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
