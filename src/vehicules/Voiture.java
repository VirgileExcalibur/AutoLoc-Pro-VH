package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Représente une Voiture de l'agence, avec tous les comportements et caractéristiques de Vehicule.
 * Fille de Vehicule.
 */
public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    /**
     * Constructeur par défaut pour Vehicule.
     */
    public Voiture(){
        super();
        System.out.println("Voiture : Constructeur par défaut appelé");
        this.nombrePlaces = 0;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur paramétré pour Vehicule.
     *
     * @param immatriculation immatriculation du Vehicule.
     * @param marque marque du Vehicule.
     * @param modele modele du Vehicule.
     * @param tarifJournalier tarif Journalier du Vehicule.
     * @param nombrePlaces nombre de places du Vehicule.
     * @param typeCarburant type de carburant du Vehicule.
     * @param boiteAutomatique définit si la boîte de vitesses de la voiture est automatique.
     */
    public Voiture(String immatriculation, String marque, String modele, double tarifJournalier, int nombrePlaces, String typeCarburant, boolean boiteAutomatique){
        super(immatriculation, marque, modele, tarifJournalier);
        System.out.println("Voiture : Constructeur d'initialisation appelé");
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
        this.boiteAutomatique = boiteAutomatique;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie pour Voiture.
     *
     * @param v Voiture à copier.
     */
    public Voiture(Voiture v){
        super(v);
        System.out.println("Voiture : Constructeur de copie");
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
    }

    /**
     * Renvoie le nombre de places de la Voiture.
     *
     * @return nombre de places.
     */
    public int getNombrePlaces(){
        return this.nombrePlaces;
    }

    /**
     * Renvoie le type de carburant de la Voiture.
     *
     * @return type de carburant.
     */
    public String getTypeCarburant(){
        return this.typeCarburant;
    }

    /**
     * Renvoie si la boite de vitesse de la Voiture est automatique.
     *
     * @return true si oui, si non false.
     */
    public boolean isBoiteAutomatique(){
        return this.boiteAutomatique;
    }

    /**
     * Définit le nombre de places de la Voiture.
     *
     * @param nombrePlaces nombre de places.
     */
    public void setNombrePlaces(int nombrePlaces){
        this.nombrePlaces = nombrePlaces;
    }

    /**
     * Définit le type de carburant de la Voiture.
     *
     * @param typeCarburant type de carburant.
     */
    public void setTypeCarburant(String typeCarburant){
        this.typeCarburant = typeCarburant;
    }

    /**
     * Définit si la boite de vitesse du véhicule est automatique.
     *
     * @param boiteAutomatique booleen definissant si la boite de vitesse est automatique.
     */
    public void setBoiteAutomatique(boolean boiteAutomatique){
        this.boiteAutomatique = boiteAutomatique;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d places - %s - %s", nombrePlaces, typeCarburant, boiteAutomatique ? "Automatique" : "Manuelle");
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

    @Override
    public void planifierEntretien(int kmProchainEntretien){
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien(){
        return this.kilometrage >= this.kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        if (this.etat == EtatVehicule.LOUE) {
            System.out.println("Impossible : véhicule en cours de location.");
            return;
        }
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien");
        this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

}
