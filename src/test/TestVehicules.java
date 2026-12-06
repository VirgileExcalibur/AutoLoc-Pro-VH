package test;

import interfaces.Maintenable;
import vehicules.*;

import java.util.Scanner;

public class TestVehicules {
    //Pour plus tard : ne pas utiliser de main, plutot test sans static void pour pouvoir faire tous les tests dans la même classe, ex : class AllTests
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Vehicule test1 = new Voiture("AB-123-CD", "Renault", "Twingo", 0.0, 0, "Essence", false);
        System.out.println(Vehicule.getCompteurVehicules());
        test1.afficherInfos();

        //Véhicule est abstraite, si la ligne dessous n'est plus commentée, le programme ne compile plus.
        //Vehicule testCompil = new Vehicule("XX-XXX-XX", "Crash", "Test", 0.0);

        //Saisie au scanner
        String marque, modele;
        System.out.printf("Entrez la marque du véhicule : ");
        marque = sc.nextLine();
        System.out.printf("Entrez le modèle du véhicule : ");
        modele = sc.nextLine();

        //Test compteurvehicules et afficherInfos
        Vehicule test2 = new Moto("AB-123-CD", marque, modele, 300.0, 1103);
        System.out.println(Vehicule.getCompteurVehicules());
        test2.afficherInfos();

        //Rouler un véhicule
        test2.rouler(250);
        System.out.println(test2.toString());

        Vehicule test3 = new Utilitaire("HJ-675-KD", "Mercedes", "Sprinter", 200.0, 17.0, 0.0);
        System.out.println(Vehicule.getCompteurVehicules());

        //Véhicules avec les mêmes immatriculations
        System.out.println("test1 equals test2 : " + test1.equals(test2));
        //Véhicules avec des immatriculations différentes
        System.out.println("test3 equals test2 : " + test3.equals(test2));

        // Test affichage véhicules différends
        Vehicule[] parking = new Vehicule[3];
        parking[0] = test1;
        parking[1] = test2;
        parking[2] = test3;

        for (Vehicule veh : parking){
            veh.afficherInfos();
        }

        System.out.println("hashCode test3 : " + test3.hashCode());

        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };

        //Test polymorphisme
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v; // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }

        //Test Maintenable
        for (Vehicule v : flotte){
            if (v instanceof Maintenable){
                System.out.println(((Maintenable) v).necessiteEntretien());
            }
        }

        //Test rouler et entretien
        test3.afficherInfos();
    }
}
