package interfaces;

/**
 * Représente un élément qui peut être assuré.
 */
public interface Assurable {
    /**
     * Désigne le taux de base pour l'assurance.
     */
    double TAUX_BASE_ASSURANCE = 0.03;

    /**
     * Calcule la prime d'assurance du véhicule.
     *
     * @return le taux de base fois le tarif journalier du véhicule
     */
    double calculerPrimeAssurance();

    /**
     * Vérifie si le véhicule est assuré.
     *
     * @return true s'il est assuré, false si non.
     */
    boolean estAssure();

    /**
     * Assure le véhicule avec le montant de la Franchise.
     *
     * @param montantFranchise montant de la franchise dans la DEVISE enregistrée.
     */
    void souscrireAssurance(double montantFranchise);
}
