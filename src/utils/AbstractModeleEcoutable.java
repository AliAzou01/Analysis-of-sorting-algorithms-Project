package utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite pour un modèle écoutable fournissant la gestion des écouteurs.
 */
public abstract class AbstractModeleEcoutable implements ModeleEcoutable {
   protected List<EcouteurModele> ecouteurs;
/**
     * Constructeur de la classe AbstractModeleEcoutable.
     * Initialise la liste des écouteurs.
     */
    public AbstractModeleEcoutable() {
        this.ecouteurs=new ArrayList<EcouteurModele>();
    }

    @Override
    public void ajoutEcouteur(EcouteurModele e) {
        ecouteurs.add(e);
    }

    @Override
    public void retraitEcouteur(EcouteurModele e) {
        ecouteurs.remove(e);
    }
    
    /**
     * Méthode abstraite pour déclencher les changements dans le modèle.
     */
    protected abstract void fireChangement();

}
