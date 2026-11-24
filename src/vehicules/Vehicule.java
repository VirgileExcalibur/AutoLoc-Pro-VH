package vehicules;

public class Vehicule {
    private static int compteurVehicules;
    public static final String DEVISE = "EUR";

    private String immatriculation, marque, modele;
    private boolean disponible;
    private int kilometrage;
    private double tarif;

    public Vehicule(){
        System.out.println("Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.disponible = true;
        this.kilometrage = 0;
        this.tarif = 0.0;
    }

    public Vehicule(String immatriculation, String marque, String modele, boolean disponible, int kilometrage, double tarif){
        System.out.println("Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.disponible = disponible;
        this.kilometrage = kilometrage;
        this.tarif = tarif;
    }

    public Vehicule(Vehicule v){
        System.out.println("Constructeur de copie");
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.disponible = v.disponible;
        this.kilometrage = v.kilometrage;
        this.tarif = v.tarif;
    }

    public void rouler(int km){
        this.kilometrage += km;
        System.out.println("Après " + km + " km : Vehicule{... km=" + this.kilometrage + " ...}");
    }

    public void afficherInfos(){
        System.out.println("{immatriculation='" + this.immatriculation + "', marque='" + this.marque + "', modele='" + this.modele + "', km=" + this.kilometrage + ", tarif=" + this.tarif + ", disponible=" + this.disponible + "}");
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
        return this.disponible;
    }

    public int getKilometrage(){
        return this.kilometrage;
    }

    public double getTarif(){
        return this.tarif;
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

    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }

    public void setKilometrage(int kilometrage){
        if (kilometrage >= 0){
            this.kilometrage = kilometrage;
            return;
        }
        System.out.println("Kilométrage négatif, annulation.");
    }

    public void setTarif(double tarif){
        if(tarif >= 0.0) {
            this.tarif = tarif;
            return;
        }
        System.out.println("Tarif négatif, annulation.");
    }

    public static int getCompteurVehicules(){
        return compteurVehicules;
    }
}
