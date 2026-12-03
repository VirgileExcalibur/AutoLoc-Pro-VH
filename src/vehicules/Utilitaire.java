package vehicules;

import clients.Client;
import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    public Utilitaire(){
        super();
        System.out.println("Utilitaire : Constructeur par défaut appelé");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Utilitaire(String immatriculation, String marque, String modele, double tarif, double volumeChargement, double capaciteCharge){
        super(immatriculation, marque, modele, tarif);
        System.out.println("Utilitaire : Constructeur d'initialisation appelé");
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Utilitaire(Utilitaire u){
        super(u);
        System.out.println("Utilitaire : Constructeur de copie");
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
        this.kmProchainEntretien = u.kmProchainEntretien;
    }

    public boolean peutTransporter(double poidsKg){
        if (poidsKg <= capaciteCharge){
            return true;
        }
        return false;
    }

    public double getVolumeChargement(){
        return this.volumeChargement;
    }

    public double getCapaciteCharge(){
        return this.capaciteCharge;
    }

    public void setVolumeChargement(double volumeChargement){
        this.volumeChargement = volumeChargement;
    }

    public void setCapaciteCharge(double capaciteCharge){
        this.capaciteCharge = capaciteCharge;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %.2f %.2f", volumeChargement, capaciteCharge);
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
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien");
        this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    @Override
    public boolean estDisponiblePourReservation(){
        return this.etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours){
        if (this.etat == EtatVehicule.LOUE || this.etat == EtatVehicule.EN_MAINTENANCE){
            return;
        }
        this.etat = EtatVehicule.LOUE;
    }

    @Override
    public void libererReservation(){
        if (this.etat != EtatVehicule.LOUE){
            return;
        }
        this.etat = EtatVehicule.DISPONIBLE;
    }
}
