package test;

import location.AgenceLocation;
import vehicules.*;
import clients.*;

public class TestAgence {
    public static void main(String[] args){
        AgenceLocation agenceTest = new AgenceLocation(69, 67, 95);
        //Ajout de véhicules
        System.out.printf("\n ===== TestAgence ===== \n");
        System.out.printf(" ===== Ajout de 4 véhicules ===== \n");
        Vehicule test1 = new Voiture("AA-111-BB", "Peugeot", "208", 45.0, 5, "Essence", false);
        Vehicule test2 = new Moto("AA-222-BB", "Ducati", "Panigale V4 S", 30.0, 1103);
        Vehicule test3 = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        Vehicule test4 = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"});
        agenceTest.ajouterVehicule(test1);
        agenceTest.ajouterVehicule(test2);
        agenceTest.ajouterVehicule(test3);
        agenceTest.ajouterVehicule(test4);

        //Ajout de personnes
        System.out.printf("\n ===== Ajoute de 2 personnes ===== \n");
        Client c1 = new Particulier("Fishburne", "Laurence", "123456", "0651637424", 1961, true);
        Client c2 = new Entreprise("Reeves", "Keanu", "789101", "02649845618", 1964, "UBISOFT ENTERTAINMENT", "42192360800028");
        agenceTest.ajouterClient(c1);
        agenceTest.ajouterClient(c2);

        //Location et retour
        System.out.printf("\n ===== Location de 3 véhicules, retour de 1 ===== \n");
        agenceTest.louerVehicule(c1, test1, 10, 10);
        agenceTest.retournerVehicule("AA-111-BB");
        agenceTest.louerVehicule(c1, test2, 20, 20);
        agenceTest.louerVehicule(c2, test3, 12, 6);

        //Fonctions globales
        System.out.printf("\n ===== Tests fonctions globales ===== \n");
        agenceTest.afficherVehiculesDisponibles();
        agenceTest.compterVehiculesParCategorie();
        agenceTest.afficherFlotte();
        agenceTest.afficherStatistiques();
        agenceTest.afficherCatalogueParCategorie();
        test4.rouler(15000);
        agenceTest.afficherVehiculesAEntretenir();
        agenceTest.afficherHistoriqueClient("123456");

        //Test des protections
        System.out.printf("\n ===== Tests protections ===== \n");
        System.out.printf("\n ===== Ajout d'un client avec le même numéro de permis ===== \n");
        Client c3 = new Particulier("Fishburne", "Laurence", "123456", "0651637424", 1961, true);
        System.out.printf("Client c3 ajouté ? : ");
        System.out.println(agenceTest.ajouterClient(c3));
        System.out.printf("===== Louer un véhicule déja loué ===== \n");
        agenceTest.louerVehicule(c2, test2, 20, 30);
        System.out.printf("\n ===== Entretenir un véhicule en location ===== \n");
        agenceTest.effectuerEntretien("AA-222-BB");
        System.out.printf("\n ===== Rendre un véhicule déja rendu ===== \n");
        agenceTest.retournerVehicule("AA-111-BB");

        //Test toString
        System.out.printf("\n ===== Test toString ===== \n");
        System.out.println(agenceTest);
    }
}
