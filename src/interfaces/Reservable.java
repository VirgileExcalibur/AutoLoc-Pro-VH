package interfaces;

import clients.Client;

/**
 * Représente un élément qui peut être réservé.
 */
public interface Reservable {
    /**
     * Vérifie si un véhicule est disponible pour réservation.
     *
     * @return true s'il est disponible, false s'il est déjà loué ou en cours de maintenance.
     */
    boolean estDisponiblePourReservation();

    /**
     * Vérifie si un véhicule est disponible pour la réservation, si oui, il le passe en loué.
     *
     * @param client client qui loue le véhicule
     * @param dureeJours durée de location en jours (doit être positive)
     */
    void reserver(Client client, int dureeJours);

    /**
     * Libère la réservation d'un véhicule.
     */
    void libererReservation();
}
