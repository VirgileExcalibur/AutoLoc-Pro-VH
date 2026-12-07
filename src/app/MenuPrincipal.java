package app;

import clients.*;
import location.*;
import vehicules.*;
import java.util.Locale;
import java.util.Scanner;

public class MenuPrincipal {
    //Fonctions helper Scanner
    public static int askInt(Scanner scanner){
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        int ret = scanner.nextInt();
        scanner.nextLine();
        return ret;
    }

    public static double askDouble(Scanner scanner){
        if (!scanner.hasNextDouble()){
            scanner.nextLine();
            return -1.0;
        }
        double ret = scanner.nextDouble();
        scanner.nextLine();
        return ret;
    }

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
        autolocpro.rechercherParImmatriculation("AS-619-AK").rouler(15000);

        //éléments menu principal
        String[] MainMenu = new String[]{"Ajouter un véhicule", "Ajouter un client", "Louer un véhicule", "Retourner un véhicule", "Afficher la flotte complète", "Afficher les véhicules disponibles", "Afficher les véhicules à entretenir", "Effectuer l'entretien d'un véhicule", "Afficher les statistiques de l'agence", "Afficher le catalogue par catégorie", "Afficher l'historique d'un client"};
        int choice = -1;
        Scanner scanner = new Scanner(System.in);
        //Mettre la locale en US pour les floats
        scanner.useLocale(Locale.US);
        //Afficher la flotte de véhicules au début, et les clients
        System.out.println("===== Données incluses de base pour la démonstration =====");
        autolocpro.afficherFlotte();
        System.out.println("==== Clients =====");
        System.out.println(autolocpro.rechercherClientParPermis("123456"));
        System.out.println(autolocpro.rechercherClientParPermis("789101"));
        //Main loop
        do {
            System.out.printf("\n========== AUTOLOC PRO ==========\n");
            for (int i = 1; i <= MainMenu.length; i++) {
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
                    System.out.printf("Entrez le type de Véhicule (Voiture, Moto, Utilitaire, VehiculeLuxe) : ");
                    String typeVeh = scanner.nextLine();
                    System.out.printf("Entrez l'immatriculation : ");
                    String immatVeh = scanner.nextLine();
                    System.out.printf("Entrez la marque : ");
                    String marqueVeh = scanner.nextLine();
                    System.out.printf("Entrez le modèle : ");
                    String modeleVeh = scanner.nextLine();
                    double tarifVeh = -1.0;
                    do {
                        System.out.printf("Entrez le tarif (ex : 150.5) : ");
                        tarifVeh = askDouble(scanner);
                    } while (tarifVeh < 0.0);
                    //Per type specific entries
                    switch(typeVeh){
                        case "Voiture":
                            int nombrePlaces = -1;
                            do {
                                System.out.printf("Entrez le nombre de places : ");
                                nombrePlaces = askInt(scanner);
                            } while (nombrePlaces < 0);
                            System.out.printf("Entrez le type de carburant : ");
                            String typeCarburant = scanner.nextLine();
                            //Entrée en string au lieu de boolean
                            System.out.printf("Boite automatique ? (Oui, Non) : ");
                            String boiteAutomatiqueS = scanner.nextLine();
                            boolean boiteAutomatiqueB;
                            if (boiteAutomatiqueS.equals("Oui")) {
                                boiteAutomatiqueB = true;
                            }
                            else if (boiteAutomatiqueS.equals("Non")) {
                                boiteAutomatiqueB = false;
                            }
                            else {
                                System.out.println("Entrée invalide, annulation.");
                                break;
                            }
                            if (autolocpro.ajouterVehicule(new Voiture(immatVeh, marqueVeh, modeleVeh, tarifVeh, nombrePlaces, typeCarburant, boiteAutomatiqueB))){
                                System.out.println("Voiture ajoutée ! ");
                            }
                            else {
                                System.out.println("Un véhicule avec cette immatriculation existe déjà, annulation.");
                            }
                            break;
                        case "Moto":
                            int cylindree = -1;
                            do {
                                System.out.printf("Entrez la cylindrée (en cm3) : ");
                                cylindree = askInt(scanner);
                            } while (cylindree < 0);
                            if (autolocpro.ajouterVehicule(new Moto(immatVeh, marqueVeh, modeleVeh, tarifVeh, cylindree))){
                                System.out.println("Moto ajoutée ! ");
                            }
                            else {
                                System.out.println("Un véhicule avec cette immatriculation existe déjà, annulation.");
                            }
                            break;
                        case "Utilitaire":
                            double volumeChar = -1;
                            do {
                                System.out.printf("Entrez le volume de chargement (en m3) : ");
                                volumeChar = askDouble(scanner);
                            } while (volumeChar < 0);
                            double capaChar = -1;
                            do {
                                System.out.printf("Entrez la capacité de charge (en kg) : ");
                                capaChar = askDouble(scanner);
                            } while (capaChar < 0);
                            if (autolocpro.ajouterVehicule(new Utilitaire(immatVeh, marqueVeh, modeleVeh, tarifVeh, volumeChar, capaChar))){
                                System.out.println("Utilitaire ajouté ! ");
                            }
                            else {
                                System.out.println("Un véhicule avec cette immatriculation existe déjà, annulation.");
                            }
                            break;
                        case "VehiculeLuxe":
                            int nombrePlacesL = -1;
                            do {
                                System.out.printf("Entrez le nombre de places : ");
                                nombrePlacesL = askInt(scanner);
                            } while (nombrePlacesL < 0);
                            System.out.printf("Entrez le type de carburant : ");
                            String typeCarburantL = scanner.nextLine();
                            //Entrée en string au lieu de boolean
                            System.out.printf("Boite automatique ? (Oui, Non) : ");
                            String boiteAutomatiqueSL = scanner.nextLine();
                            boolean boiteAutomatiqueBL;
                            if (boiteAutomatiqueSL.equals("Oui")) {
                                boiteAutomatiqueBL = true;
                            }
                            else if (boiteAutomatiqueSL.equals("Non")) {
                                boiteAutomatiqueBL = false;
                            }
                            else {
                                System.out.println("Entrée invalide, annulation.");
                                break;
                            }
                            System.out.printf("Chauffeur inclus ? (Oui, Non) : ");
                            String chauffeurInclusS = scanner.nextLine();
                            boolean chauffeurInclusB;
                            if (chauffeurInclusS.equals("Oui")) {
                                chauffeurInclusB = true;
                            }
                            else if (chauffeurInclusS.equals("Non")){
                                chauffeurInclusB = false;
                            }
                            else {
                                System.out.println("Entrée invalide, annulation.");
                                break;
                            }
                            System.out.printf("Entrez la liste des options (ex : Sièges Chauffants, Toit ouvrant, Carplay) : ");
                            String[] options = scanner.nextLine().split(", ");
                            if (autolocpro.ajouterVehicule(new VehiculeLuxe(immatVeh, marqueVeh, modeleVeh, tarifVeh, nombrePlacesL, typeCarburantL, boiteAutomatiqueBL, chauffeurInclusB, options))){
                                System.out.println("VehiculeLuxe ajouté ! ");
                            }
                            else {
                                System.out.println("Un véhicule avec cette immatriculation existe déjà, annulation.");
                            }
                            break;
                        default:
                            System.out.println("Choix invalide ! Retour au menu");
                            break;
                    }
                    break;
                case 2 :
                    System.out.printf("Entrez le type de Client (Client, Entreprise, Particulier) : ");
                    String typeCli = scanner.nextLine();
                    System.out.printf("Entrez le nom : ");
                    String nomCli = scanner.nextLine();
                    System.out.printf("Entrez le prenom : ");
                    String prenomCli = scanner.nextLine();
                    System.out.printf("Entrez le numéro de permis : ");
                    String numPermisCli = scanner.nextLine();
                    System.out.printf("Entrez le numéro de téléphone : ");
                    String numTelCli = scanner.nextLine();
                    int anneeCli = -1;
                    do {
                        System.out.printf("Entrez l'année de naissance : ");
                        anneeCli = askInt(scanner);
                    } while (anneeCli < 0);
                    switch(typeCli){
                        case "Client":
                            if (autolocpro.ajouterClient(new Client(nomCli, prenomCli, numPermisCli, numTelCli, anneeCli))){
                                System.out.println("Client ajouté !");
                            }
                            else {
                                System.out.println("Un client avec ce numéro de permis existe déjà, annulation.");
                            }
                            break;
                        case "Entreprise":
                            System.out.printf("Entrez la raison sociale : ");
                            String raisonSociale = scanner.nextLine();
                            System.out.printf("Entrez le siret : ");
                            String siret = scanner.nextLine();
                            if (autolocpro.ajouterClient(new Entreprise(nomCli, prenomCli, numPermisCli, numTelCli, anneeCli, raisonSociale, siret))){
                                System.out.println("Entreprise ajoutée !");
                            }
                            else {
                                System.out.println("Un client avec ce numéro de permis existe déjà, annulation.");
                            }
                            break;
                        case "Particulier":
                            System.out.printf("Est assuré depuis plus d'un an ? (Oui, Non) : ");
                            String estAssurePlusUnAnS = scanner.nextLine();
                            boolean estAssurePlusUnAnB;
                            if (estAssurePlusUnAnS.equals("Oui")){
                                estAssurePlusUnAnB = true;
                            }
                            else if (estAssurePlusUnAnS.equals("Non")){
                                estAssurePlusUnAnB = false;
                            }
                            else {
                                System.out.printf("Entrée invalide, annulation.");
                                break;
                            }
                            if (autolocpro.ajouterClient(new Particulier(nomCli, prenomCli, numPermisCli, numTelCli, anneeCli, estAssurePlusUnAnB))){
                                System.out.println("Client ajouté !");
                            }
                            else {
                                System.out.println("Un client avec ce numéro de permis existe déjà, annulation.");
                            }
                            break;
                        default:
                            System.out.println("Choix invalide ! Retour au menu");
                            break;
                    }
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
                    if (autolocpro.retournerVehicule(immatRet)){
                        System.out.println("Retour réussi !");
                    }
                    break;
                case 5 :
                    autolocpro.afficherFlotte();
                    break;
                case 6 :
                    autolocpro.afficherVehiculesDisponibles();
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
                case 11 :
                    System.out.printf("Entrez le numéro de permis du client : ");
                    String numPermisHis = scanner.nextLine();
                    autolocpro.afficherHistoriqueClient(numPermisHis);
                    break;
                case 0 :
                    break;
                default :
                    System.out.println("Choix invalide ! Retour au menu");
                    break;
            }
        } while(choice != 0);

        System.out.println("Au revoir !");
        scanner.close();
    }
}
