public abstract class SolidoGeometrico {
    protected String cor;

    public SolidoGeometrico(String cor) {
        this.cor = cor;
    }

    public abstract double volume();
}
