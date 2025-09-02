public class Cubo extends SolidoGeometrico {
    private double aresta;

    public Cubo(String cor, double aresta) {
        super(cor);
        this.aresta = aresta;
    }

    @Override
    public double volume() {
        return Math.pow(aresta, 3);
    }
}
