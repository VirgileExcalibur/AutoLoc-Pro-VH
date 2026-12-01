package test;

import vehicules.*;

import java.util.Scanner;

public class TestVehicules {
    //Pour plus tard : ne pas utiliser de main, plutot test sans static void pour pouvoir faire tous les tests dans la même classe, ex : class AllTests
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Vehicule test1 = new Voiture("AB-123-CD", "Renault", "Twingo", 0.0, 0, "Essence", false);
        System.out.println(Vehicule.getCompteurVehicules());
        test1.afficherInfos();

//      String marque, modele;
//      System.out.println("Entrez la marque de la voiture : ");
//      marque = sc.nextLine();
//      System.out.println("Entrez le modèle de la voiture : ");
//      modele = sc.nextLine();

        Vehicule test2 = new Moto("AB-123-CD", "Ducati", "Panigale V4 S", 300.0, 1103);
        System.out.println(Vehicule.getCompteurVehicules());
        test2.afficherInfos();

        test2.rouler(250);
        System.out.println(test2.toString());

        Vehicule test3 = new Utilitaire("HJ-675-KD", "Mercedes", "Sprinter", 200.0, 17.0, 0.0);
        System.out.println(Vehicule.getCompteurVehicules());

        System.out.println("test1 equals test2 : " + test1.equals(test2));
        System.out.println("test3 equals test2 : " + test3.equals(test2));
        Vehicule[] parking = new Vehicule[3];
        parking[0] = test1;
        parking[1] = test2;
        parking[2] = test3;

        for (Vehicule caisse : parking){
            caisse.afficherInfos();
        }

        System.out.println("hashCode test3 : " + test3.hashCode());



        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v; // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }
    }
}
