package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {
    public static void main(String[] args){
        Client test1 = new Client();
        Client test2 = new Client("Hamraoui", "Virgile", "1234", "0781187535", 2006);
        Client test3 = new Client("Hamraoui", "Virgil", "1234", "0781187535", 2006);
        Client test4 = new Client(test2);
        Client test5 = new Client("Hamraoui", "Virgile", "1235", "0781187535", 2006);

        System.out.println("test2 equals test3 : " + test2.equals(test3));
        System.out.println("test2 equals test5 : " + test2.equals(test5));

        System.out.println(test2.calculerAge(2026));
        System.out.println("hashCode test3 : " + test3.hashCode());

        //Test polymorphisme

        Client c1 = new Client();
        Client c2 = new Particulier("Hamraoui", "Virgile", "1234", "0781187535", 2006, true);
        Client c3 = new Entreprise("Martin", "Paul", "P456", "0611111111", 1980, "ACME", "12345678900012");

        System.out.println(c1.calculerRemise()); // 0.0
        System.out.println(c2.calculerRemise()); // 0.05
        System.out.println(c3.calculerRemise()); // 0.1
    }
}
