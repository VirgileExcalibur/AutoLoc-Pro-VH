package test;

import vehicules.Vehicule;

import java.util.Scanner;

public class TestVehicules {
    //Pour plus tard : ne pas utiliser de main, plutot test sans static void pour pouvoir faire tous les tests dans la même classe, ex : class AllTests
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Vehicule test1 = new Vehicule();
        test1.afficherInfos();
        String marque, modele;
        System.out.println("Entrez la marque de la voiture : ");
        marque = sc.nextLine();
        System.out.println("Entrez le modèle de la voiture : ");
        modele = sc.nextLine();
        Vehicule test2 = new Vehicule("AB-123-CD", marque, modele, true, 0, 0.0);
        test2.afficherInfos();
        test2.rouler(250);
    }
}
