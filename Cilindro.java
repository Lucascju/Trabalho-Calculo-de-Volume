public class Cilindro extends SolidoGeometrico {
    private double raio, altura;

    public Cilindro(String cor, double raio, double altura) {
        super(cor);
        this.raio = raio;
        this.altura = altura;
    }

    @Override
    public double volume() {
        return Math.PI * Math.pow(raio, 2) * altura;
    }
}
