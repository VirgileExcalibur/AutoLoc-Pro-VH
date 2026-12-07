package interfaces;

/**
 * Représente un élément qui peut être maintenu.
 */
public interface Maintenable {
    /**
     * Désigne la distance en km entre chaque entretien.
     */
    int KM_ENTRE_ENTRETIENS = 10000;

    /**
     * Fixe le kilométrage auquel le prochain entretien devra avoir lieu.
     *
     * @param kmProchainEntretien distance en km avant du prochain entretien
     */
    void planifierEntretien(int kmProchainEntretien);

    /**
     * Vérifie si le véhicule nécessite un entretien.
     *
     * @return true si le véhicule a atteint le kilométrage du prochain entretien, false si non.
     */
    boolean necessiteEntretien();

    /**
     * Effectue l'entretien du véhicule.
     */
    void effectuerEntretien();
}
