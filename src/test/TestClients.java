package test;

import clients.Client;

public class TestClients {
    public static void main(String[] args){
        Client test1 = new Client();
        Client test2 = new Client("Hamraoui", "Virgile", "1234", "0781187535", 2006);
        Client test3 = new Client(test2);
        System.out.println(test2.calculerAge(2026));
    }
}
