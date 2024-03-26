package utils;

/**
 * Interface pour un modèle écoutable, permettant d'ajouter et de retirer des
 * écouteurs.
 */
interface ModeleEcoutable {

    /**
     * Ajoute un écouteur au modèle.
     * 
     * @param e L'écouteur à ajouter.
     */
    public void ajoutEcouteur(EcouteurModele e);

    /**
     * Retire un écouteur du modèle.
     * 
     * @param e L'écouteur à retirer.
     */
    public void retraitEcouteur(EcouteurModele e);
}
