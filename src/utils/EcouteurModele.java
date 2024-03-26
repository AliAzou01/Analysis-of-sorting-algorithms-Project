package utils;

/**
 * Interface pour les écouteurs de modèle.
 */
public interface EcouteurModele {

    /**
     * Méthode invoquée lorsqu'un modèle observé est mis à jour.
     * 
     * @param source La source qui a déclenché la mise à jour du modèle.
     */
    public void modelMisAJour(Object source);
}
