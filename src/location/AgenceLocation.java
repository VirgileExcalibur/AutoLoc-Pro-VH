package location;

import clients.Client;
import vehicules.*;
import interfaces.Maintenable;
import java.util.ArrayList;


//Dans cette classe, j'ai trouvé plus simple que nbVehicules, nbClients, et nbContrats soient le max des éléments que l'on peut avoir dans chacun,
//comme j'ai décidé d'utiliser des ArrayList<>, et que l'on peut récupérer le nombre d'éléments facilement.

/**
 * Gère une agence de location : sa flotte de véhicules, ses clients et ses contrats.
 */
public class AgenceLocation {
    private ArrayList<Vehicule> flotte;
    private ArrayList<Client> clients;
    private ArrayList<ContratLocation> contrats;
    private int nbVehicules, nbClients, nbContrats;

    /**
     * Constante qui définit le nombre maximum d'éléments dans chaque liste.
     */
    public static final int MAX_ELEMENTS = 256;

    /**
     * Constructeur paramétré pour AgenceLocation
     * @param capV limite de Vehicules.
     * @param capC limite de Clients.
     * @param capCo limite de Contrats.
     */
    public AgenceLocation(int capV, int capC, int capCo){
        this.nbVehicules = capV;
        this.nbClients = capC;
        this.nbContrats = capCo;
        this.flotte = new ArrayList<Vehicule>(capV);
        this.clients = new ArrayList<Client>(capC);
        this.contrats = new ArrayList<ContratLocation>(capCo);
    }

    /**
     * Renvoie le nombre de Vehicules dans la flotte de AgenceLocation.
     *
     * @return nombre de véhicules.
     */
    public int getNbVehicules(){
        return flotte.size();
    }

    /**
     * Renvoie le nombre de Clients de AgenceLocation.
     *
     * @return nombre de Clients.
     */
    public int getNbClients(){
        return clients.size();
    }

    /**
     * Renvoie le nombre de Contrats.
     *
     * @return nombre de Contrats.
     */
    public int getNbContrats(){
        return contrats.size();
    }

    /**
     * Renvoie les informations de l'agence.
     *
     * @return String du nombre de véhicules, de clients et de contrats de l'agence, avec leurs limites.
     */
    @Override
    public String toString(){
        return String.format("Agence : %d/%d véhicule(s) - %d/%d client(s) - %d/%d contrat(s)", flotte.size(), nbVehicules, clients.size(), nbClients, contrats.size(), nbContrats);
    }

    /**
     * Recherche d'un véhicule.
     * @param immat immatriculation du véhicule recherché
     * @return renvoie le véhicule, sinon null si la flotte est vide, ou que le véhicule est introuvable.
     */
    public Vehicule rechercherParImmatriculation(String immat){
        if (this.flotte.isEmpty()){
            return null;
        }
        for (Vehicule curVeh : flotte){
            if (curVeh.getImmatriculation().equals(immat)){
                return curVeh;
            }
        }
        return null;
    }

    /**
     * Affiche la liste des véhicules disponibles à la location.
     */
    public void afficherVehiculesDisponibles(){
        if (this.flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        System.out.println("===== Vehicules disponibles dans la flotte =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getEtat() == EtatVehicule.DISPONIBLE){
                System.out.println(curVeh);
            }
        }
    }

    /**
     * Permet de créer un contrat de location pour louer un véhicule, enregistré dans l'agence.
     *
     * @param c Client qui loue le véhicule
     * @param v Véhicule loué
     * @param dateDebut numéro du jour de début du contrat entre 1 et 365.
     * @param duree durée en jours du contrat (au moins 1).
     * @return un contrat de location si toutes les informations sont conformes, si non, renvoie null
     */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree){
        if (c == null){
            System.out.println("Client introuvable, annulation.");
            return null;
        }
        if (v == null){
            System.out.println("Véhicule introuvable, annulation.");
            return null;
        }
        if (contrats.size() == nbContrats){
            System.out.println("Liste des contrats pleine, annulation.");
            return null;
        }
        if (!v.estDisponiblePourReservation()){
            System.out.println("Le véhicule n'est pas disponible actuellement, annulation.");
            return null;
        }
        if ( duree <=0 ){
            System.out.println("Durée invalide, annulation.");
            return null;
        }
        if (dateDebut <= 0 || dateDebut > 365 ){
            System.out.println("Date de début en dehors des limites, annulation.");
            return null;
        }
        ContratLocation newContr = new ContratLocation(c, v, dateDebut, duree);
        contrats.add(newContr);
        System.out.printf("Contrat de location : %s \n", newContr);
        System.out.printf("Montant total : %.2f %s \n", newContr.calculerMontantTotal(), Vehicule.DEVISE);
        return newContr;
    }

    /**
     * Affiche les statistiques globales de l'agence :
     * - Somme du montant des contrats cloturés
     * - Taux d'occupation des véhicules
     * - Nombre de véhicules nécessitant un entretien
     */
    public void afficherStatistiques(){
        System.out.println("===== Statistiques Globales Agence =====");
        if (contrats.isEmpty()){
            System.out.println("Aucune statistique sur les contrats à afficher.");
        }
        else {
            double totalContr = 0.0;
            for (ContratLocation curContr : contrats){
                if(curContr.isCloture()){
                    totalContr += curContr.calculerMontantTotal();
                }
            }
            System.out.printf("Somme montant contrats cloturés : %.2f %s \n", totalContr, Vehicule.DEVISE);
        }
        if (flotte.isEmpty()){
            System.out.println("Aucune statistique sur les véhicules à afficher.");
        }
        else {
            int nbOccup = 0;
            int nbRevis = 0;
            for (Vehicule curVeh : flotte){
                if(curVeh.getEtat() == EtatVehicule.LOUE){
                    nbOccup++;
                }
                if (curVeh instanceof Maintenable){
                    Maintenable vehMaint = (Maintenable) curVeh;
                    if (vehMaint.necessiteEntretien()){
                        nbRevis++;
                    }
                }
            }
            double tauxOccup = (double) nbOccup / flotte.size() * 100;
            System.out.printf("Taux d'occupation des véhicules : %.2f %% \n", tauxOccup);
            System.out.printf("Nombre de véhicules nécessitant un entretien : %d \n", nbRevis);
        }
    }

    /**
     * Affiche le nombre de véhicules par catégories.
     */
    public void compterVehiculesParCategorie(){
        if (flotte.isEmpty()){
            System.out.println("Aucun véhicule à compter.");
            return;
        }
        int nbVoiture = 0, nbMoto = 0, nbUtilitaire = 0, nbVehiculeLuxe = 0;
        for (Vehicule curVeh : flotte){
            if (curVeh instanceof VehiculeLuxe){
                nbVehiculeLuxe++;
            }
            else if (curVeh instanceof Moto) {
                nbMoto++;
            }
            else if (curVeh instanceof Utilitaire){
                nbUtilitaire++;
            }
            else{
                nbVoiture++;
            }
        }
        System.out.println("==== Nombre de véhicules par catégories =====");
        System.out.printf("Voiture(s) : %d \n", nbVoiture);
        System.out.printf("Moto(s) : %d \n", nbMoto);
        System.out.printf("Utilitaire(s) : %d \n", nbUtilitaire);
        System.out.printf("Voiture(s) de luxe : %d \n", nbVehiculeLuxe);
    }

    /**
     * Ajoute un véhicule à l'agence
     *
     * @param v véhicule à ajouter
     * @return true si le véhicule à bien été ajouté, sinon false si le véhicule est invalide, un véhicule avec cette immatriculation existe déja ou la flotte est pleine
     */
    public boolean ajouterVehicule(Vehicule v){
        if (v == null){
            System.out.println("Véhicule invalide, annulation.");
            return false;
        }
        if (flotte.size() == nbVehicules){
            System.out.println("Flotte de véhicules pleine, annulation.");
            return false;
        }
        if (rechercherParImmatriculation(v.getImmatriculation()) != null){
            return false;
        }
        this.flotte.add(v);
        return true;
    }

    /**
     * Ajoute un client à l'agence
     *
     * @param c client à ajouter
     * @return true si le client à bien été ajouté, sinon false si le client est invalide, un client avec ce numéro de permis existe déja ou la liste de clients est pleine
     */

    public boolean ajouterClient(Client c){
        if (c == null){
            System.out.println("Client invalide, annulation.");
            return false;
        }
        if (clients.size() == nbClients){
            System.out.println("Liste des clients pleine, annulation.");
            return false;
        }
        if (rechercherClientParPermis(c.getNumeroPermis()) != null){
            return false;
        }
        this.clients.add(c);
        return true;
    }

    /**
     * Recherche un client par son numéro de permis
     * @param numeroPermis numéro de permis du client recherché
     * @return le client si trouvé, sinon renvoie null si aucun client n'existe ou que le client n'a pas été trouvé
     */
    public Client rechercherClientParPermis(String numeroPermis){
        if (clients.isEmpty()){
            return null;
        }
        for (Client curCli : clients){
            if (curCli.getNumeroPermis().equals(numeroPermis)){
                return curCli;
            }
        }
        return null;
    }

    /**
     * Rend un véhicule loué, cloture le contrat
     * @param immat immatriculation du véhicule à rendre
     * @return true si le contrat a bien été clôturé, false si la liste des contrats est vide ou que le contrat n'a pas été trouvé
     */
    public boolean retournerVehicule(String immat){
        if (contrats.isEmpty()){
            System.out.println("Liste des contrats vide, annulation.");
            return false;
        }
        for (ContratLocation curContr : contrats){
            if (curContr.getVehicule().getImmatriculation().equals(immat) && !curContr.isCloture()){
                curContr.cloturerContrat();
                return true;
            }
        }
        System.out.println("Aucun contrat trouvé, annulation.");
        return false;
    }

    /**
     * Affiche la flotte complète de véhicules de l'agence.
     */
    public void afficherFlotte(){
        if (flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        System.out.println("===== Flotte de véhicules =====");
        for (Vehicule curVeh : flotte){
            System.out.println(curVeh);
        }
        System.out.println("===============================");
    }

    /**
     * Affiche la liste des véhicules nécessitant un entretien.
     */
    public void afficherVehiculesAEntretenir(){
        if (flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        boolean vehTrouve = false;
        System.out.println("===== Véhicules à entretenir =====");
        for (Vehicule curVeh : flotte){
            if (curVeh instanceof Maintenable){
                Maintenable vehMaint = (Maintenable) curVeh;
                if (vehMaint.necessiteEntretien()){
                    System.out.println(curVeh);
                    vehTrouve = true;
                }
            }
        }
        if (!vehTrouve){
            System.out.println("Aucun véhicule à entretenir trouvé.");
        }
    }

    /**
     * Effectue l'entretien sur le véhicule choisi.
     * @param immat immatriculation du véhicule choisi
     * @return true si l'entretien a été effectué, false si la flotte est vide, que le véhicule est introuvable, ou qu'il est en cours de location
     */
    public boolean effectuerEntretien(String immat){
        if (flotte.isEmpty()){
            System.out.println("Flotte vide, annulation.");
            return false;
        }
        for (Vehicule curVeh : flotte){
            if (curVeh.getImmatriculation().equals(immat)){
                if (curVeh.getEtat() == EtatVehicule.LOUE){
                    System.out.println("Véhicule en cours de location, annulation.");
                    return false;
                }
                if (curVeh instanceof Maintenable){
                    Maintenable vehMaint = (Maintenable) curVeh;
                    vehMaint.effectuerEntretien();
                    return true;
                }
            }
        }
        System.out.println("Entretien non effectué, véhicule introuvable.");
        return false;
    }

    /**
     * Affiche le catalogue de véhicules par catégories.
     */
    public void afficherCatalogueParCategorie(){
        if (flotte.isEmpty()){
            System.out.println("Flotte vide, annulation.");
            return;
        }
        System.out.println("===== Catalogue des véhicules par catégorie =====");
        System.out.println("===== Voiture(s) =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getCategorie().equals("Voiture")){
                System.out.println(curVeh);
            }
        }
        System.out.println("===== Moto(s) =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getCategorie().equals("Moto")){
                System.out.println(curVeh);
            }
        }
        System.out.println("===== Utilitaire(s) =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getCategorie().equals("Utilitaire")){
                System.out.println(curVeh);
            }
        }
        System.out.println("===== Vehicules de Luxe =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getCategorie().equals("VehiculeLuxe")){
                System.out.println(curVeh);
            }
        }
    }

    /**
     * Affiche l'historique de contrats d'un client.
     * @param numeroPermis numéro de permis du client.
     */
    public void afficherHistoriqueClient(String numeroPermis){
        if (this.contrats.isEmpty()){
            System.out.println("Liste des contrats vide, annulation.");
            return;
        }
        boolean contrTrouve = false;
        System.out.printf("===== Liste des contrats pour : %s ===== \n", numeroPermis);
        for (ContratLocation curContr : contrats){
            if (curContr.getClient().getNumeroPermis().equals(numeroPermis)){
                System.out.println(curContr);
                contrTrouve = true;
            }
        }
        if (!contrTrouve){
            System.out.println("Contrat introuvable.");
        }
    }
}
