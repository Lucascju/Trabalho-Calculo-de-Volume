public class Piramide extends SolidoGeometrico {
    private double arestaBase, altura;

    public Piramide(String cor, double arestaBase, double altura) {
        super(cor);
        this.arestaBase = arestaBase;
        this.altura = altura;
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.pow(arestaBase, 2) * altura;
    }
}
