public class Algorithm {
    private String name;
    private int nb_comparaison;
    private double exec_time;

    public Algorithm(String name){
        this.name=name;
        nb_comparaison=0;
        exec_time=0;
    }

    public int[] sort(int[] tab){
        return tab;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
    }

}
