package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.vehicule.reserver(this.client, this.dureeJours);
        this.cloture = false;
    }

    public double calculerMontantTotal(){
        return this.vehicule.calculerTarifLocation(this.dureeJours) * (1 - this.client.calculerRemise());
    }

    public void cloturerContrat(){
        this.cloture = true;
        this.vehicule.libererReservation();
    }

    public Client getClient(){
        return this.client;
    }

    public Vehicule getVehicule(){
        return this.vehicule;
    }

    public int getDateDebut(){
        return this.dateDebut;
    }

    public int getDureeJours(){
        return this.dureeJours;
    }

    public boolean isCloture(){
        return this.cloture;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return (client.equals(autre.client) && vehicule.equals(autre.vehicule) && dateDebut == autre.dateDebut);
    }

    @Override
    public int hashCode(){
        return Objects.hash(client, vehicule, dateDebut);
    }

    @Override
    public String toString(){
        return String.format("%s - %s - %d - %d - %s", client, vehicule, dateDebut, dureeJours, cloture ? "Clôturé" : "En cours");
    }
}
