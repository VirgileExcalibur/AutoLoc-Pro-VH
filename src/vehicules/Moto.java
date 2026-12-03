package vehicules;

import clients.Client;
import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    public Moto(){
        super();
        System.out.println("Moto : Constructeur par défaut appelé");
        this.cylindree = 0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Moto(String immatriculation, String marque, String modele, double tarifJournalier, int cylindree){
        super(immatriculation, marque, modele, tarifJournalier);
        System.out.println("Moto : Constructeur d'initialisation appelé");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Moto(Moto m){
        super(m);
        System.out.println("Moto : Constructeur de copie");
        this.cylindree = m.cylindree;
        this.kmProchainEntretien = m.kmProchainEntretien;
    }

    public boolean necessitePermisA2OuA(){
        if (cylindree > 125){
            return true;
        }
        return false;
    }

    public int getCylindree(){
        return this.cylindree;
    }

    public void setCylindree(int cylindree){
        this.cylindree = cylindree;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d", cylindree);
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
