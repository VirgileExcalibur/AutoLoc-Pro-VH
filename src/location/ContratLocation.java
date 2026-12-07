package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

/**
 * Gère un contrat de location avec un Client, un Véhicule, et des dates.
 */
public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /**
     * Constructeur paramétré pour ContratLocation
     *
     * @param c Client choisi.
     * @param v Vehicule choisi.
     * @param dateDebut date de début du contrat (entre 1 et 365).
     * @param dureeJours durée en jours du contrat.
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.vehicule.reserver(this.client, this.dureeJours);
        this.cloture = false;
    }

    /**
     * Renvoie le montant total du Contrat.
     *
     * @return montant total du Contrat.
     */
    public double calculerMontantTotal(){
        return this.vehicule.calculerTarifLocation(this.dureeJours) * (1 - this.client.calculerRemise());
    }

    /**
     * Clôture le Contrat de location.
     */
    public void cloturerContrat(){
        this.cloture = true;
        this.vehicule.libererReservation();
    }

    /**
     * Renvoie le Client du Contrat.
     *
     * @return Client.
     */
    public Client getClient(){
        return this.client;
    }

    /**
     * Renvoie le Vehicule du Contrat.
     *
     * @return Vehicule.
     */
    public Vehicule getVehicule(){
        return this.vehicule;
    }

    /**
     * Renvoie la date de début du Contrat.
     *
     * @return date de début.
     */
    public int getDateDebut(){
        return this.dateDebut;
    }

    /**
     * Renvoie la durée du Contrat.
     *
     * @return durée en jours.
     */
    public int getDureeJours(){
        return this.dureeJours;
    }

    /**
     * Renvoie si le Contrat est Clôturé.
     *
     * @return true si oui, si non false.
     */
    public boolean isCloture(){
        return this.cloture;
    }

    /**
     * Vérifie si un Contrat de location est le même que celui comparé.
     *
     * @param obj l'objet avec lequel on va comparer.
     * @return true si oui, si non false (compare client, véhicule et date de début).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return (client.equals(autre.client) && vehicule.equals(autre.vehicule) && dateDebut == autre.dateDebut);
    }

    /**
     * Renvoie le hashCode du Contrat, à partir des objets Client, Vehicule et la date de début.
     *
     * @return le hashCode.
     */
    @Override
    public int hashCode(){
        return Objects.hash(client, vehicule, dateDebut);
    }

    /**
     * Renvoie les informations du Contrat.
     *
     * @return String des informations du Contrat.
     */
    @Override
    public String toString(){
        return String.format("%s - %s - %d - %d - %s", client, vehicule, dateDebut, dureeJours, cloture ? "Clôturé" : "En cours");
    }
}
