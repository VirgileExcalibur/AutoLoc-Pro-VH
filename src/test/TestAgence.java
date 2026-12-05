package test;

import location.AgenceLocation;
import vehicules.*;

public class TestAgence {
    public static void main(String[] args){
        AgenceLocation feur = new AgenceLocation(69, 67, 95);
        //Ajout de véhicules
        Vehicule test1 = new Voiture("AA-111-BB", "Peugeot", "208", 45.0, 5, "Essence", false);
        Vehicule test2 = new Moto("AA-222-BB", "Ducati", "Panigale V4 S", 30.0, 1103);
        Vehicule test3 = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        Vehicule test4 = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"});
        feur.ajouterVehicule(test1);
        feur.ajouterVehicule(test2);
        feur.ajouterVehicule(test3);
        feur.ajouterVehicule(test4);
        //
        feur.afficherVoituresDisponibles();
        feur.compterVehiculesParCategorie();
        feur.afficherFlotte();
        feur.afficherStatistiques();
        feur.afficherCatalogueParCategorie();
    }
}
