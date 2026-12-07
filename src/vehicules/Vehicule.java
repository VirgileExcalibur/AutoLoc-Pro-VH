package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

/**
 * Représente un véhicule de l'agence, avec les informations et les comportements communs à toutes les catégories (assurance, réservation).
 * Cette classe est abstraite, seules les classes filles peuvent être crées
 */
public abstract class Vehicule implements Assurable, Reservable{
    private static int compteurVehicules;

    /**
     * Définit la devise monétaire utilisée par l'application.
     */
    public static final String DEVISE = "EUR";

    protected String immatriculation, marque, modele;
    protected EtatVehicule etat;
    protected int kilometrage;
    protected double tarifJournalier;
    private double franchise;
    private boolean assure;

    /**
     * Constructeur par défaut pour Vehicule.
     */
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

    /**
     * Constructeur paramétré pour Vehicule.
     *
     * @param immatriculation immatriculation du véhicule.
     * @param marque marque du véhicule.
     * @param modele modèle du véhicule.
     * @param tarifJournalier tarif journalier du véhicule.
     */
    protected Vehicule(String immatriculation, String marque, String modele, double tarifJournalier){
        System.out.println("Vehicule : Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.etat = EtatVehicule.DISPONIBLE;
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.setTarifJournalier(tarifJournalier);
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    /**
     * Constructeur de copie pour Vehicule.
     *
     * @param v Vehicule à copier.
     */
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

    /**
     * Fait rouler un véhicule, ajoute des km à son kilométrage.
     *
     * @param km nombre de km à ajouter au kilométrage
     */
    public void rouler(int km){
        if (km < 0){
            System.out.println("Distance négative, annulation.");
            return;
        }
        this.kilometrage += km;
        System.out.printf("Après %d km : ", km);
        this.afficherInfos();
    }

    /**
     * Affiche les informations du véhicule.
     */
    public void afficherInfos(){
        System.out.println(this.getCategorie() + " : {immatriculation='" + this.immatriculation + "', marque='" + this.marque + "', modele='" + this.modele + "', km=" + this.kilometrage + ", tarif=" + this.tarifJournalier + ", etat=" +  this.etat + "}");
    }

    //getters
    /**
     * Renvoie l'immatriculation du véhicule.
     *
     * @return l'immatriculation.
     */
    public String getImmatriculation(){
        return this.immatriculation;
    }

    /**
     * Renvoie la marque du véhicule.
     *
     * @return la marque.
     */
    public String getMarque(){
        return this.marque;
    }

    /**
     * Renvoie le modèle du véhicule.
     *
     * @return le modèle.
     */
    public String getModele(){
        return this.modele;
    }

    /**
     * Renvoie le kilométrage du véhicule.
     *
     * @return le kilométrage.
     */
    public int getKilometrage(){
        return this.kilometrage;
    }

    /**
     * Renvoie le tarif journalier du véhicule.
     *
     * @return le tarif journalier.
     */
    public double getTarifJournalier(){
        return this.tarifJournalier;
    }

    /**
     * Définit la marque du véhicule.
     *
     * @param marque marque du véhicule.
     */
    public void setMarque(String marque){
        this.marque = marque;
    }

    /**
     * Définit le modèle du véhicule.
     *
     * @param modele modèle du véhicule.
     */
    public void setModele(String modele){
        this.modele = modele;
    }

    /**
     * Définit l'état du véhicule, selon Maintenable.
     *
     * @param etat l'état du véhicule.
     */
    public void setEtat(EtatVehicule etat){
        this.etat = etat;
    }

    /**
     * Renvoie l'état du véhicule.
     *
     * @return l'état du véhicule.
     */
    public EtatVehicule getEtat(){
        return this.etat;
    }

    /**
     * Définit le kilométrage du véhicule en km.
     *
     * @param kilometrage kilométrage en km.
     */
    public void setKilometrage(int kilometrage){
        if (kilometrage >= 0){
            this.kilometrage = kilometrage;
            return;
        }
        System.out.println("Kilométrage négatif, annulation.");
    }

    /**
     * Renvoie si le véhicule est disponible.
     *
     * @return true si oui, si non false.
     */
    public boolean isDisponible(){
        return this.etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Définit le tarif journalier du véhicule.
     *
     * @param tarifJournalier tarif journalier dans la DEVISE enregistrée.
     */
    public void setTarifJournalier(double tarifJournalier){
        if(tarifJournalier >= 0.0) {
            this.tarifJournalier = tarifJournalier;
            return;
        }
        System.out.println("Tarif négatif, annulation.");
    }

    /**
     * Renvoie le compteur total de véhicules.
     *
     * @return compteur de véhicules.
     */
    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    /**
     * Renvoie les informations du véhicule.
     *
     * @return String des informations du véhicule.
     */
    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat);
    }

    /**
     * Vérifie si un véhicule est le même que celui comparé.
     *
     * @param obj l'objet avec lequel on va comparer.
     * @return true si oui, si non false.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    /**
     * Renvoie le hashCode du véhicule, selon l'immatriculation.
     *
     * @return le hashCode.
     */
    @Override
    public int hashCode(){
        return immatriculation.hashCode();
    }

    /**
     * Calcule le tarif de location à partir du nombre de jours.
     *
     * @param nbJours nombre en jours de la location.
     * @return tarif de location.
     */
    public abstract double calculerTarifLocation(int nbJours);

    /**
     * Renvoie la catégorie selon le véhicule.
     *
     * @return la catégorie.
     */
    public abstract String getCategorie();

    /**
     * Journalise une action.
     *
     * @param action action à journaliser.
     */
    protected void journaliser(String action){
        System.out.printf("[LOG] %s %s : %s%n", this.getCategorie(), immatriculation, action);
    }

    /**
     * Calcule la prime d'assurance.
     *
     * @return TAUX_BASE_ASSURANCE * tarifJournalier du véhicule.
     */
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /**
     * Vérifie si le véhicule est assuré.
     *
     * @return true si oui, si non false.
     */
    @Override
    public boolean estAssure(){
        return this.assure;
    }

    /**
     * Souscrit à une assurance sur le véhicule actuel.
     *
     * @param montantFranchise montant de la franchise dans la DEVISE enregistrée.
     */
    @Override
    public void souscrireAssurance(double montantFranchise){
        this.franchise = montantFranchise;
        this.assure = true;
    }

    /**
     * Vérifie si le véhicule est disponible pour être loué.
     *
     * @return true si oui, si non false.
     */
    @Override
    public boolean estDisponiblePourReservation(){
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Réserve un véhicule si disponible.
     *
     * @param client client qui loue le véhicule
     * @param dureeJours durée de location en jours (doit être positive)
     */
    @Override
    public void reserver(Client client, int dureeJours){
        if (!estDisponiblePourReservation()){
            return;
        }
        this.etat = EtatVehicule.LOUE;
    }

    /**
     * Libère une réservation si le véhicule est loué.
     */
    @Override
    public void libererReservation(){
        if (this.etat == EtatVehicule.LOUE){
            this.etat = EtatVehicule.DISPONIBLE;
        }
    }
}
