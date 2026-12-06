package app;

import location.AgenceLocation;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args){
        //initialisation AgenceLocation
        AgenceLocation autolocpro = new AgenceLocation(AgenceLocation.MAX_ELEMENTS, AgenceLocation.MAX_ELEMENTS, AgenceLocation.MAX_ELEMENTS);

        //éléments menu principal
        String[] MainMenu = new String[]{"Ajouter un véhicule", "Ajouter un client", "Louer un véhicule", "Retourner un véhicule", "Afficher la flotte complète", "Afficher les véhicules disponibles", "Afficher les véhicules à entretenir", "Effectuer l'entretien d'un véhicule", "Afficher les statistiques de l'agence", "Afficher le catalogue par catégorie"};
        int choice = -1;
        Scanner scanner = new Scanner(System.in);
        //Main loop
        do {
            System.out.printf("========== AUTOLOC PRO ==========\n");
            for (int i = 1; i < 11; i++) {
                System.out.printf("%d. %s \n", i, MainMenu[i - 1]);
            }
            System.out.println("0. Quitter");
            System.out.printf("Entrez votre choix : ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1 :
                    break;
                case 2 :
                    break;
                case 3 :
                    break;
                case 4 :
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
                    String immat = scanner.nextLine();
                    autolocpro.effectuerEntretien(immat);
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
