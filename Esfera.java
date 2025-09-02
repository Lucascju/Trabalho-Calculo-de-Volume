public class Esfera extends SolidoGeometrico {
    private double raio;

    public Esfera(String cor, double raio) {
        super(cor);
        this.raio = raio;
    }

    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
    }
}
