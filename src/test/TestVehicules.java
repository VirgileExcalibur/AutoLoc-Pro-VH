package test;

import vehicules.*;

import java.util.Scanner;

public class TestVehicules {
    //Pour plus tard : ne pas utiliser de main, plutot test sans static void pour pouvoir faire tous les tests dans la même classe, ex : class AllTests
    public static void main(String[] args){

        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, true, new String[]{"WiFi", "Bar"})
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
