package vehicules;

/**
 * Désigne l'état que peut avoir un véhicule,
 * et le comportement que doivent avoir des fonctions sur un Véhicule.
 * Exemple : un véhicule EN_MAINTENANCE ne peut pas passer à LOUE directement.
 */
public enum EtatVehicule {
    DISPONIBLE, LOUE, EN_MAINTENANCE
}
