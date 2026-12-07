package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Représente une Moto de l'agence, avec tous les comportements et caractéristiques de Vehicule.
 * Fille de Vehicule.
 */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree; // en cm3
    private int kmProchainEntretien;

    /**
     * Constructeur par défaut pour Moto.
     */
    public Moto(){
        super();
        System.out.println("Moto : Constructeur par défaut appelé");
        this.cylindree = 0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur paramétré pour Moto.
     *
     * @param immatriculation immatriculation de la Moto.
     * @param marque immatriculation de la Moto.
     * @param modele modele de la Moto.
     * @param tarifJournalier tarif journalier de la Moto.
     * @param cylindree cylindree de la Moto en cm3
     */
    public Moto(String immatriculation, String marque, String modele, double tarifJournalier, int cylindree){
        super(immatriculation, marque, modele, tarifJournalier);
        System.out.println("Moto : Constructeur d'initialisation appelé");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie de Moto
     *
     * @param m Moto à copier.
     */
    public Moto(Moto m){
        super(m);
        System.out.println("Moto : Constructeur de copie");
        this.cylindree = m.cylindree;
        this.kmProchainEntretien = m.kmProchainEntretien;
    }

    /**
     * Vérifie la cylindrée, et renvoie si la moto nécessite un permis A2 / A.
     *
     * @return true si oui, si non false.
     */
    public boolean necessitePermisA2OuA(){
        if (cylindree > 125){
            return true;
        }
        return false;
    }

    /**
     * Renvoie la cylindrée de la Moto.
     *
     * @return cylindrée en cm3.
     */
    public int getCylindree(){
        return this.cylindree;
    }

    /**
     * Définit la cylindrée de la Moto.
     *
     * @param cylindree cylindree de la Moto en cm3.
     */
    public void setCylindree(int cylindree){
        this.cylindree = cylindree;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d cm3", cylindree);
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        return getTarifJournalier() * nbJours;
    }

    @Override
    public String getCategorie(){
        return "Moto";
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
