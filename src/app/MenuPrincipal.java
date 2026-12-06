package app;

import clients.*;
import location.*;
import vehicules.*;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args){
        //initialisation AgenceLocation
        AgenceLocation autolocpro = new AgenceLocation(AgenceLocation.MAX_ELEMENTS, AgenceLocation.MAX_ELEMENTS, AgenceLocation.MAX_ELEMENTS);

        //Ajout de données de test
        autolocpro.ajouterClient(new Particulier("Fishburne", "Laurence", "123456", "0651637424", 1961, true));
        autolocpro.ajouterClient(new Entreprise("Reeves", "Keanu", "789101", "02649845618", 1964, "UBISOFT ENTERTAINMENT", "42192360800028"));

        autolocpro.ajouterVehicule(new Voiture("DL-038-KT", "Honda", "S2000", 210.0, 2, "Essence", false));
        autolocpro.ajouterVehicule(new Utilitaire("GL-248-PR", "Peugeot", "Partner", 150.0, 3.3, 650));
        autolocpro.ajouterVehicule(new Moto("EP-718-BA", "Ducati", "Panigale V4 S", 300.0, 1103));
        autolocpro.ajouterVehicule(new Voiture("AS-619-AK", "Audi", "A4", 160.0, 5, "Diesel", false));
        autolocpro.ajouterVehicule(new VehiculeLuxe("KD-324-EB", "Bentley", "Continental GT", 850.0, 4, "Essence", true, false, new String[]{"Touring Spec", "Sièges Confort", "Bentley Dynamic Ride"}));

        //éléments menu principal
        String[] MainMenu = new String[]{"Ajouter un véhicule", "Ajouter un client", "Louer un véhicule", "Retourner un véhicule", "Afficher la flotte complète", "Afficher les véhicules disponibles", "Afficher les véhicules à entretenir", "Effectuer l'entretien d'un véhicule", "Afficher les statistiques de l'agence", "Afficher le catalogue par catégorie"};
        int choice = -1;
        Scanner scanner = new Scanner(System.in);
        //Main loop
        do {
            System.out.printf("\n========== AUTOLOC PRO ==========\n");
            for (int i = 1; i < 11; i++) {
                System.out.printf("%d. %s \n", i, MainMenu[i - 1]);
            }
            System.out.println("0. Quitter");
            System.out.printf("Entrez votre choix : ");
            // Vérifie si l'entrée est bien un entier
            if (scanner.hasNextInt()){
                choice = scanner.nextInt();
            }
            else {
                choice = 99;
            }
            scanner.nextLine();
            System.out.printf("\n");
            switch(choice){
                case 1 :
                    break;
                case 2 :
                    break;
                case 3 :
                    System.out.printf("Entrez le numéro de permis du client : ");
                    String numPermisLoc = scanner.nextLine();
                    System.out.printf("Entrez l'immatriculation du véhicule : ");
                    String immatLoc = scanner.nextLine();
                    System.out.printf("Entrez la date de début : ");
                    if (!scanner.hasNextInt()){
                        scanner.nextLine();
                        System.out.println("Entrée invalide, annulation.");
                        break;
                    }
                    int dateDebutLoc = scanner.nextInt();
                    scanner.nextLine();
                    System.out.printf("Entrez la durée : ");
                    if (!scanner.hasNextInt()){
                        scanner.nextLine();
                        System.out.println("Entrée invalide, annulation.");
                        break;
                    }
                    int dureeLoc = scanner.nextInt();
                    scanner.nextLine();
                    autolocpro.louerVehicule(autolocpro.rechercherClientParPermis(numPermisLoc), autolocpro.rechercherParImmatriculation(immatLoc), dateDebutLoc, dureeLoc);
                    break;
                case 4 :
                    System.out.printf("Entrez l'immatriculation du véhicule : ");
                    String immatRet = scanner.nextLine();
                    autolocpro.retournerVehicule(immatRet);
                    break;
                case 5 :
                    autolocpro.afficherFlotte();
                    break;
                case 6 :
                    autolocpro.afficherVoituresDisponibles();
                    break;
                case 7 :
                    autolocpro.afficherVehiculesAEntretenir();
                    break;
                case 8 :
                    System.out.printf("Entrez l'immatriculation du véhicule : ");
                    String immatEntr = scanner.nextLine();
                    autolocpro.effectuerEntretien(immatEntr);
                    break;
                case 9 :
                    autolocpro.afficherStatistiques();
                    break;
                case 10 :
                    autolocpro.afficherCatalogueParCategorie();
                    break;
                case 0 :
                    break;
                default :
                    System.out.println("Choix invalide ! Retour au menu");
                    break;
            }
        } while(choice != 0);

        System.out.println("Au revoir !");
    }
}
