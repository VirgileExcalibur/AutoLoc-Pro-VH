package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

public abstract class Vehicule implements Assurable, Reservable{
    private static int compteurVehicules;
    public static final String DEVISE = "EUR";

    protected String immatriculation, marque, modele;
    protected EtatVehicule etat;
    protected int kilometrage;
    protected double tarifJournalier;
    private double franchise;
    private boolean assure;

    protected Vehicule(){
        System.out.println("Vehicule : Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.etat = EtatVehicule.DISPONIBLE;
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    protected Vehicule(String immatriculation, String marque, String modele, double tarifJournalier){
        System.out.println("Vehicule : Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.etat = EtatVehicule.DISPONIBLE;
        this.kilometrage = 0;
        this.tarifJournalier = tarifJournalier;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    protected Vehicule(Vehicule v){
        System.out.println("Vehicule : Constructeur de copie");
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.etat = v.etat;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.franchise = v.franchise;
        this.assure = v.assure;
        compteurVehicules++;
    }

    public void rouler(int km){
        this.kilometrage += km;
        System.out.println("Après " + km + " km : Vehicule{... km=" + this.kilometrage + " ...}");
    }

    public void afficherInfos(){
        System.out.println("{immatriculation='" + this.immatriculation + "', marque='" + this.marque + "', modele='" + this.modele + "', km=" + this.kilometrage + ", tarif=" + this.tarifJournalier + ", etat=" +  this.etat + "}");
    }

    //getters
    public String getImmatriculation(){
        return this.immatriculation;
    }

    public String getMarque(){
        return this.marque;
    }

    public String getModele(){
        return this.modele;
    }

    public boolean isDisponible(){
        return etat == EtatVehicule.DISPONIBLE;
    }

    public int getKilometrage(){
        return this.kilometrage;
    }

    public double getTarifJournalier(){
        return this.tarifJournalier;
    }

    public void setImmatriculation(String immatriculation){
        this.immatriculation = immatriculation;
    }

    public void setMarque(String marque){
        this.marque = marque;
    }

    public void setModele(String modele){
        this.modele = modele;
    }

    public void setEtat(EtatVehicule etat){
        this.etat = etat;
    }

    public EtatVehicule getEtat(){
        return this.etat;
    }

    public void setKilometrage(int kilometrage){
        if (kilometrage >= 0){
            this.kilometrage = kilometrage;
            return;
        }
        System.out.println("Kilométrage négatif, annulation.");
    }

    public void setTarifJournalier(double tarifJournalier){
        if(tarifJournalier >= 0.0) {
            this.tarifJournalier = tarifJournalier;
            return;
        }
        System.out.println("Tarif négatif, annulation.");
    }

    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode(){
        return immatriculation.hashCode();
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action){
        System.out.printf("[LOG] %s %s : %s%n", this.getCategorie(), immatriculation, action);
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure(){
        return this.assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise){
        this.franchise = montantFranchise;
        this.assure = true;
    }

    @Override
    public boolean estDisponiblePourReservation(){
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours){
        if (this.etat == EtatVehicule.LOUE || this.etat == EtatVehicule.EN_MAINTENANCE){
            return;
        }
        this.setEtat(EtatVehicule.LOUE);
    }

    @Override
    public void libererReservation(){
        this.setEtat(EtatVehicule.DISPONIBLE);
    }
}
