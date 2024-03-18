package model.generators;

public abstract class Generator {
    protected int[] tab;
    protected int size;

    public Generator(int size) {
        this.size = size;

    }

    public int[] getTab() {
        return this.tab;
    }

    public abstract int[] generate(); 
    
}
