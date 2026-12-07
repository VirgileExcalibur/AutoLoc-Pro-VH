package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Représente un Utilitaire de l'agence, avec tous les comportements et caractéristiques de Vehicule.
 * Fille de Vehicule.
 */
public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement; // en m3
    private double capaciteCharge; // en kg
    private int kmProchainEntretien;

    /**
     * Constructeur par défaut d'un Utilitaire.
     */
    public Utilitaire(){
        super();
        System.out.println("Utilitaire : Constructeur par défaut appelé");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur paramétré d'un Utilitaire.
     *
     * @param immatriculation immatriculation de l'Utilitaire.
     * @param marque marque de l'Utilitaire.
     * @param modele modele de l'Utilitaire.
     * @param tarif tarif de l'Utilitaire.
     * @param volumeChargement volume de chargement en m3 de l'Utilitaire.
     * @param capaciteCharge capacité de charge de kg de l'Utilitaire.
     */
    public Utilitaire(String immatriculation, String marque, String modele, double tarif, double volumeChargement, double capaciteCharge){
        super(immatriculation, marque, modele, tarif);
        System.out.println("Utilitaire : Constructeur d'initialisation appelé");
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie d'un Utilitaire.
     *
     * @param u Utilitaire à copier.
     */
    public Utilitaire(Utilitaire u){
        super(u);
        System.out.println("Utilitaire : Constructeur de copie");
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
        this.kmProchainEntretien = u.kmProchainEntretien;
    }

    /**
     * Vérifie si l'Utilitaire peut transporter un poids donné.
     *
     * @param poidsKg poids en kg.
     * @return true si oui, si non false.
     */
    public boolean peutTransporter(double poidsKg){
        if (poidsKg <= capaciteCharge){
            return true;
        }
        return false;
    }

    /**
     * Renvoie le volume de chargement de l'Utilitaire.
     *
     * @return volume de chargement en m3.
     */
    public double getVolumeChargement(){
        return this.volumeChargement;
    }

    /**
     * Envoie la capacité de charge de l'Utilitaire.
     *
     * @return capacité de charge en kg.
     */
    public double getCapaciteCharge(){
        return this.capaciteCharge;
    }

    /**
     * Définit le volume de chargement de l'Utilitaire.
     *
     * @param volumeChargement volume de chargement en m3.
     */
    public void setVolumeChargement(double volumeChargement){
        this.volumeChargement = volumeChargement;
    }

    /**
     * Définit la capacité de charge de l'utilitaire.
     *
     * @param capaciteCharge capacité de charge en kg.
     */
    public void setCapaciteCharge(double capaciteCharge){
        this.capaciteCharge = capaciteCharge;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %.2f m3 - %.2f kg", volumeChargement, capaciteCharge);
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        return getTarifJournalier() * nbJours + 20.0;
    }

    @Override
    public String getCategorie(){
        return "Utilitaire";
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
