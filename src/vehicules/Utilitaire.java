package vehicules;

public class Utilitaire extends Vehicule{
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immatriculation, String marque, String modele, double tarif, double volumeChargement, double capaciteCharge){
        super(immatriculation, marque, modele, tarif);
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
    }

    public boolean peutTransporter(double poidsKg){
        if (poidsKg <= capaciteCharge){
            return true;
        }
        return false;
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
}
