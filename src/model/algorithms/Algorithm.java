package model.algorithms;

import utils.AbstractModeleEcoutable;
import utils.EcouteurModele;

/**
 * Classe abstraite représentant un algorithme de tri.
 */
public abstract class Algorithm extends AbstractModeleEcoutable {
    /**
     * Nom de l'algorithme
     */
    private String name;

    /**
     * Nombre de comparaisons effectuées
     */
    private long nb_comparaison;

    /**
     * Temps d'exécution de l'algorithme
     */
    private double exec_time;

    /**
     * Indices pour suivre l'état de l'algorithme
     */
    private int index1, index2;

    /**
     * Tableau à trier
     */
    private int[] tab;

    /**
     * Constructeur de la classe Algorithm.
     * 
     * @param name Le nom de l'algorithme.
     */
    public Algorithm(String name) {
        this.name = name;
        this.nb_comparaison = 0;
        this.exec_time = 0;
        this.index1 = 0;
        this.index2 = 0;
    }

    /**
     * Getter pour le nom de l'algorithme.
     * 
     * @returns Le nom de l'algorithme.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter pour le nombre de comparaisons effectuées.
     * 
     * @returns Le nombre de comparaisons effectuées.
     */
    public long getNb_comparaison() {
        return nb_comparaison;
    }

    /**
     * Setter pour le nombre de comparaisons effectuées.
     * 
     * @param nb_comparaison Le nombre de comparaisons effectuées.
     */
    public void setNb_comparaison(long nb_comparaison) {
        this.nb_comparaison = nb_comparaison;
    }

    /**
     * Getter pour le temps d'exécution de l'algorithme.
     * 
     * @returns Le temps d'exécution de l'algorithme.
     */
    public double getExec_time() {
        return exec_time;
    }

    /**
     * Setter pour le temps d'exécution de l'algorithme.
     * exec_time
     * 
     * @param Le nouveau temps d'exécution de l'algorithme.
     */
    public void setExec_time(double exec_time) {
        this.exec_time = exec_time;

        // première et Dernière instruction effectuée par l'algorithme
        // Donc on appelle fire changement pour assurer que toutes les détails sont à
        // jour
        fireChangement();
    }

    /**
     * Méthode de tri.
     * 
     * @param tab Le tableau à trier.
     * @returns Le tableau trié.
     */
    public abstract int[] sort(int[] tab);

    /**
     * Getter pour le tableau à trier.
     * 
     * @returns Le tableau à trier.
     */
    public int[] getTab() {
        return tab;
    }

    /**
     * Setter pour le tableau à trier.
     * 
     * @param tab Le tableau à trier.
     */
    public void setTab(int[] tab) {
        this.tab = tab;
        fireChangement();
    }

    /**
     * Getter pour l'index 1.
     * 
     * @returns L'index 1.
     */
    public int getIndex1() {
        return index1;
    }

    /**
     * Setter pour l'index 1.
     * 
     * @param index1 L'index 1.
     */
    public void setIndex1(int index1) {
        this.index1 = index1;
        fireChangement();
    }

    /**
     * Getter pour l'index 2.
     * 
     * @returns L'index 2.
     */
    public int getIndex2() {
        return index2;
    }

    /**
     * Setter pour l'index 2.
     * 
     * @param index2 L'index 2.
     */
    public void setIndex2(int index2) {
        this.index2 = index2;
        fireChangement();
    }

    /**
     * Méthode pour notifier les écouteurs de changement.
     */
    @Override
    protected void fireChangement() {
        for (EcouteurModele e : super.ecouteurs) {
            e.modelMisAJour(this);
        }
    }
}
