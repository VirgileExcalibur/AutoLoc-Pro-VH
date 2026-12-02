package vehicules;

public class Moto extends Vehicule{
    private int cylindree;
    private int kmProchainEntretien;

    public Moto(){
        super();
        System.out.println("Moto : Constructeur par défaut appelé");
        this.cylindree = 0;
    }

    public Moto(String immatriculation, String marque, String modele, double tarifJournalier, int cylindree){
        super(immatriculation, marque, modele, tarifJournalier);
        System.out.println("Moto : Constructeur d'initialisation appelé");
        this.cylindree = cylindree;
    }

    public Moto(Moto m){
        super(m);
        System.out.println("Moto : Constructeur de copie");
        this.cylindree = m.cylindree;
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
}
