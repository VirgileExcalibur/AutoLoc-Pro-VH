package vehicules;

import clients.Client;
import interfaces.Maintenable;
import interfaces.Reservable;

public class Voiture extends Vehicule implements Maintenable, Reservable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    public Voiture(){
        super();
        System.out.println("Voiture : Constructeur par défaut appelé");
        this.nombrePlaces = 0;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(String immatriculation, String marque, String modele, double tarifJournalier, int nombrePlaces, String typeCarburant, boolean boiteAutomatique){
        super(immatriculation, marque, modele, tarifJournalier);
        System.out.println("Voiture : Constructeur d'initialisation appelé");
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
        this.boiteAutomatique = boiteAutomatique;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(Voiture v){
        super(v);
        System.out.println("Voiture : Constructeur de copie");
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
    }

    public int getNombrePlaces(){
        return this.nombrePlaces;
    }

    public String getTypeCarburant(){
        return this.typeCarburant;
    }

    public boolean isBoiteAutomatique(){
        return this.boiteAutomatique;
    }

    public void setNombrePlaces(int nombrePlaces){
        this.nombrePlaces = nombrePlaces;
    }

    public void setTypeCarburant(String typeCarburant){
        this.typeCarburant = typeCarburant;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique){
        this.boiteAutomatique = boiteAutomatique;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" - %d %s %s", nombrePlaces, typeCarburant, boiteAutomatique ? "Automatique" : "Manuelle");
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
