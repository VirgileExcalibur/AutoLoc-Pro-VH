package location;

import clients.Client;
import vehicules.*;
import interfaces.Maintenable;
import java.util.ArrayList;


//Dans cette classe, j'ai trouvé plus simple que nbVehicules, nbClients, et nbContrats soient le max des éléments que l'on peut avoir dans chacun,
//comme j'ai décidé d'utiliser des ArrayList<>, et que l'on peut récupérer le nombre d'éléments facilement.
public class AgenceLocation {
    private ArrayList<Vehicule> flotte;
    private ArrayList<Client> clients;
    private ArrayList<ContratLocation> contrats;
    private int nbVehicules, nbClients, nbContrats;
    public static final int MAX_ELEMENTS = 256;

    public AgenceLocation(int capV, int capC, int capCo){
        this.nbVehicules = capV;
        this.nbClients = capC;
        this.nbContrats = capCo;
        this.flotte = new ArrayList<Vehicule>(capV);
        this.clients = new ArrayList<Client>(capC);
        this.contrats = new ArrayList<ContratLocation>(capCo);
    }

    public int getNbVehicules(){
        return this.nbVehicules;
    }

    public int getNbClients(){
        return this.nbClients;
    }

    public int getNbContrats(){
        return this.nbContrats;
    }

    public Vehicule rechercherParImmatriculation(String immat){
        if (this.flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return null;
        }
        for (Vehicule curVeh : flotte){
            if (curVeh.getImmatriculation().equals(immat)){
                return curVeh;
            }
        }
        return null;
    }

    public Client rechercheClientParPermis(String numeroPermis){
        if (this.clients.isEmpty()){
            System.out.println("La liste des clients est vide, annulation.");
            return null;
        }
        for (Client curCli : clients){
            if (curCli.getNumeroPermis().equals(numeroPermis)){
                return curCli;
            }
        }
        return null;
    }

    public void afficherVoituresDisponibles(){
        if (this.flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        System.out.println("===== Voitures disponibles dans la flotte =====");
        for (Vehicule curVeh : flotte){
            if (curVeh.getEtat() == EtatVehicule.DISPONIBLE){
                curVeh.afficherInfos();
            }
        }
    }

    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree){
        if (c == null){
            System.out.println("Client vide, annulation.");
            return null;
        }
        if (v == null){
            System.out.println("Véhicule vide, annulation.");
            return null;
        }
        if (contrats.size() == nbContrats){
            System.out.println("Liste des contrats pleine, annulation.");
            return null;
        }
        if (!v.estDisponiblePourReservation()){
            System.out.println("Le véhicule n'est actuellement pas disponible, annulation.");
            return null;
        }
        if (dateDebut < 0 || duree <=0 ){
            System.out.println("Date de début ou durée invalide, annulation.");
            return null;
        }
        ContratLocation newContr = new ContratLocation(c, v, dateDebut, duree);
        contrats.add(newContr);
        return newContr;
    }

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
            System.out.printf("Somme montant contrats cloturés : %.2f € \n", totalContr);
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
            double tauxOccup = nbOccup / flotte.size() * 100;
            System.out.printf("Taux d'occupation des véhicules : %.2f %% \n", tauxOccup);
            System.out.printf("Nombre de véhicules nécessitant un entretien : %d \n", nbRevis);
        }
    }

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

    public boolean ajouterVehicule(Vehicule v){
        if (v == null){
            System.out.println("Véhicule invalide, annulation.");
            return false;
        }
        if (flotte.size() == nbVehicules){
            System.out.println("Flotte de véhicules pleine, annulation.");
            return false;
        }
        for (Vehicule curVeh : flotte){
            if (curVeh.equals(v)){
                return false;
            }
        }
        this.flotte.add(v);
        return true;
    }

    public boolean ajouterClient(Client c){
        if (c == null){
            System.out.println("Client invalide, annulation.");
            return false;
        }
        if (clients.size() == nbClients){
            System.out.println("Liste des clients pleine, annulation.");
            return false;
        }
        for (Client curCli : clients){
            if (curCli.equals(c)){
                return false;
            }
        }
        this.clients.add(c);
        return true;
    }

    public Client rechercherClientParPermis(String numeroPermis){
        if (clients.isEmpty()){
            System.out.println("Liste des clients vide, annulation.");
            return null;
        }
        for (Client curCli : clients){
            if (curCli.getNumeroPermis().equals(numeroPermis)){
                return curCli;
            }
        }
        System.out.println("Client introuvable, annulation.");
        return null;
    }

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

    public void afficherFlotte(){
        if (flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        System.out.println("===== Flotte de véhicules =====");
        for (Vehicule curVeh : flotte){
            System.out.println(curVeh);
        }
    }

    public void afficherVehiculesAEntretenir(){
        if (flotte.isEmpty()){
            System.out.println("La flotte est vide, annulation.");
            return;
        }
        System.out.println("===== Véhicules à entretenir =====");
        for (Vehicule curVeh : flotte){
            if (curVeh instanceof Maintenable){
                Maintenable vehMaint = (Maintenable) curVeh;
                if (vehMaint.necessiteEntretien()){
                    System.out.println(curVeh);
                }
            }

        }
    }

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

    public void afficherHistoriqueClient(String numeroPermis){
        if (this.contrats.isEmpty()){
            System.out.println("Liste des contrats vide, annulation.");
            return;
        }
        System.out.printf("===== Liste des contrats pour : %s ===== \n", numeroPermis);
        for (ContratLocation curContr : contrats){
            if (curContr.getClient().getNumeroPermis().equals(numeroPermis)){
                System.out.println(curContr);
            }
        }
    }
}
