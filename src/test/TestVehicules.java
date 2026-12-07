package test;

import interfaces.Maintenable;
import vehicules.*;

import java.util.Scanner;

public class TestVehicules {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Vehicule test1 = new Voiture("AB-123-CD", "Renault", "Twingo", 0.0, 0, "Essence", false);
        Vehicule test4 = new Voiture("AB-123-CD", "Renault", "Twizy", 0.0, 0, "Electrique", false);
        Vehicule test5 = new Moto();
        Vehicule test6 = new Moto((Moto) test5);

        System.out.printf("\n ===== Vérifications constructeurs ===== \n");
        System.out.printf("Constructeur par défaut : ");
        test5.afficherInfos();
        System.out.printf("Constructeur de copie (copie direct du par défaut) : ");
        test6.afficherInfos();


        //Véhicule est abstraite, si la ligne dessous n'est plus commentée, le programme ne compile plus.
        //Vehicule testCompil = new Vehicule("XX-XXX-XX", "Crash", "Test", 0.0);

        //Saisie au scanner
        System.out.printf("\n ===== Saisie au scanner ===== \n");
        String marque, modele;
        System.out.printf("Entrez la marque du véhicule : ");
        marque = sc.nextLine();
        System.out.printf("Entrez le modèle du véhicule : ");
        modele = sc.nextLine();

        //Test compteurvehicules et afficherInfos
        Vehicule test2 = new Moto("AB-123-CD", marque, modele, 300.0, 1103);
        System.out.printf("Compteur véhicules : %d \n", Vehicule.getCompteurVehicules());
        test2.afficherInfos();

        //Rouler un véhicule
        System.out.printf("\n ===== Test rouler ===== \n");
        System.out.println(test2.toString());
        test2.rouler(250);
        System.out.println(test2.toString());

        System.out.printf("\n ===== Ajout d'un autre véhicule pour tester le compteur ===== \n");
        System.out.printf("Compteur véhicules : %d \n", Vehicule.getCompteurVehicules());
        Vehicule test3 = new Utilitaire("HJ-675-KD", "Mercedes", "Sprinter", 200.0, 17.0, 250.0);
        System.out.printf("Compteur véhicules : %d \n", Vehicule.getCompteurVehicules());

        //Véhicules avec les mêmes immatriculations
        System.out.printf("\n ===== Tests equals immatriculations ===== \n");
        System.out.println("test1 equals test4 (même immat): " + test1.equals(test4));
        System.out.println("test1 == test4 (même immat): " + (test1 == test4));
        System.out.println("hashcode test1 : " + test1.hashCode());
        System.out.println("hashCode test4 : " + test4.hashCode());
        //Véhicules avec des immatriculations différentes
        System.out.println("test3 equals test2 (immat différente, et type différent) : " + test3.equals(test2));
        //Véhicule copié
        System.out.println("test5 equals test6 (Véhicule copié) : " + test5.equals(test6));

        // Test affichage véhicules différents
        System.out.printf("\n ===== Affichage de différents types de véhicules ===== \n");
        Vehicule[] parking = new Vehicule[3];
        parking[0] = test1;
        parking[1] = test2;
        parking[2] = test3;

        for (Vehicule veh : parking){
            veh.afficherInfos();
        }

        System.out.printf("\n ===== Test HashCode ===== \n");
        System.out.println("hashcode test2 : " + test2.hashCode());
        System.out.println("hashCode test3 : " + test3.hashCode());

        System.out.printf("\n ===== Création d'une flotte ===== \n");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };

        //Test polymorphisme
        System.out.printf("\n ===== Test polymorphisme ===== \n");
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v; // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }

        //Test Maintenable
        System.out.printf("\n ===== Affichage des véhicules nécessitant un entretien ===== \n");
        for (Vehicule v : flotte){
            if (v instanceof Maintenable){
                System.out.println(v + " - nécessite un entretien : " + ((Maintenable) v).necessiteEntretien());
            }
        }

        //Test rouler et entretien
        System.out.printf("\n ===== Test rouler et entretien ===== \n");
        test3.afficherInfos();
        Maintenable s = (Utilitaire) test3;
        System.out.println("Nécessite entretien avant avoir roulé : " + s.necessiteEntretien());
        test3.rouler(25000);
        System.out.println("Nécessite entretien après avoir roulé : " + s.necessiteEntretien());
        s.effectuerEntretien();
        System.out.println("Nécessite entretien après avoir effectué l'entretien : " + s.necessiteEntretien());
        test3.afficherInfos();

        //Test peutTransporter Utilitaire
        System.out.printf("\n ===== Test peutTransporter ===== \n");
        System.out.printf("1300 kg : ");
        System.out.println(((Utilitaire) test3).peutTransporter(1300));
        System.out.printf("175 kg : ");
        System.out.println(((Utilitaire) test3).peutTransporter(175));

        //Test Assurable
        System.out.printf("\n ===== Test Assurable ===== \n");
        System.out.printf("Assuré avant souscription : ");
        System.out.println(test3.estAssure());
        System.out.printf("Véhicule assuré (franchise 750 EUR) : ");
        test3.souscrireAssurance(750);
        System.out.println(test3.estAssure());
        System.out.printf("Prime assurance : %.2f", test3.calculerPrimeAssurance());

        sc.close();
    }
}
