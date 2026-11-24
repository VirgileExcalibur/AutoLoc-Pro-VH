package test;

import vehicules.Vehicule;

import java.util.Scanner;

public class TestVehicules {
    //Pour plus tard : ne pas utiliser de main, plutot test sans static void pour pouvoir faire tous les tests dans la même classe, ex : class AllTests
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Vehicule test1 = new Vehicule("AB-123-CD", "Renault", "Twingo", true, 0, 0.0);
        System.out.println(Vehicule.getCompteurVehicules());
        test1.afficherInfos();

//      String marque, modele;
//      System.out.println("Entrez la marque de la voiture : ");
//      marque = sc.nextLine();
//      System.out.println("Entrez le modèle de la voiture : ");
//      modele = sc.nextLine();

        Vehicule test2 = new Vehicule("AB-123-CD", "Renault", "Clio", true, 0, 0.0);
        System.out.println(Vehicule.getCompteurVehicules());
        test2.afficherInfos();

        test2.rouler(250);
        System.out.println(test2.toString());

        Vehicule test3 = new Vehicule();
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
    }
}
