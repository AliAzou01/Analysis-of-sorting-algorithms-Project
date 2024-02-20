package model.algorithms;

import utils.AbstractModeleEcoutable;
import utils.EcouteurModele;

public abstract class Algorithm extends AbstractModeleEcoutable {

    private String name;
    private int nb_comparaison;
    private double exec_time;

    private int index1, index2;
    private int[] tab;

    public Algorithm(String name) {
        this.name = name;
        this.nb_comparaison = 0;
        this.exec_time = 0;
        this.index1 = 0;
        this.index2 = 0;
    }

    public String getName() {
        return name;
    }

    public int getNb_comparaison() {
        return nb_comparaison;
    }

    public void setNb_comparaison(int nb_comparaison) {
        this.nb_comparaison = nb_comparaison;
    }

    public double getExec_time() {
        return exec_time;
    }

    public void setExec_time(double exec_time) {
        this.exec_time = exec_time;
        
        // Dernière instruction effectuée par l'algorithme
        // Donc on appelle fire changement pour assurer que toutes les détails sont à jour
        fireChangement();
    }

    public abstract int[] sort(int[] tab);

    public int[] getTab() {
        return tab;
    }

    public void setTab(int[] tab) {
        this.tab = tab;
        fireChangement();
    }

    public int getIndex1() {
        return index1;
    }

    public void setIndex1(int index1) {
        this.index1 = index1;
        fireChangement();
    }

    public int getIndex2() {
        return index2;
    }

    public void setIndex2(int index2) {
        this.index2 = index2;
        fireChangement();
    }

    @Override
    protected void fireChangement() {
        for (EcouteurModele e : super.ecouteurs) {
            e.modelMisAJour(this);
        }
    }
}
