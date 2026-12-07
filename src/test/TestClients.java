package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {
    public static void main(String[] args){
        System.out.printf("\n ===== Ajout de 5 clients ===== \n");
        Client test1 = new Client();
        Client test2 = new Client("Hamraoui", "Virgile", "1234", "0722222222", 2006);
        Client test3 = new Client("Hamraoui", "Virgil", "1234", "0722222222", 2006);
        Client test4 = new Client(test2);
        Client test5 = new Client("Hamraoui", "Virgile", "1235", "0722222222", 2006);

        System.out.printf("\n ===== Test equals ===== \n");
        System.out.println("test2 equals test3 : " + test2.equals(test3));
        System.out.println("test2 equals test5 : " + test2.equals(test5));
        System.out.println("test2 equals test4 : " + test2.equals(test4));
        System.out.println("test2 == test4 : " + (test2 == test4));

        System.out.printf("\n ===== Test calculerAge ===== \n");
        System.out.printf("Age personne née en 2006 : %d \n", test2.calculerAge(2026));

        //Test hashCode
        System.out.printf("\n ===== Tests hashCode ===== \n");
        System.out.println("hashCode test1 : " + test1.hashCode());
        System.out.println("hashCode test2 : " + test2.hashCode());
        System.out.println("hashCode test3 : " + test3.hashCode());

        //Test polymorphisme
        System.out.printf("\n ===== Test polymorphisme===== \n");
        Client c1 = new Client();
        Client c2 = new Particulier("Hamraoui", "Virgile", "1234", "0722222222", 2006, true);
        Client c3 = new Entreprise("Martin", "Paul", "P456", "0611111111", 1980, "ACME", "12345678900012");

        //Test Remise
        System.out.printf("\n ===== Remises ===== \n");
        System.out.printf("Remise c1 : %.2f \n", c1.calculerRemise()); // 0.0
        System.out.printf("Remise c2 : %.2f \n", c2.calculerRemise()); // 0.05
        System.out.printf("Remise c3 : %.2f \n", c3.calculerRemise()); // 0.1

        //Test toString
        System.out.printf("\n ===== toString ===== \n");
        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c3.toString());

        //compteurClients
        System.out.printf("\n ===== Test compteurClient ===== \n");
        System.out.printf("Nombre de clients : %d ", Client.getCompteurClients());
    }
}
