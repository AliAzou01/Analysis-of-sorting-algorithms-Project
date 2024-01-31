package utils;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractModeleEcoutable implements ModeleEcoutable {
   protected List<EcouteurModele> ecouteurs;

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

    protected abstract void fireChangement();

}
