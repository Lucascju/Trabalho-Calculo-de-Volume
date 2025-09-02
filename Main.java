import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        while (true) {
            System.out.println("\n=== Cálculo de Volumes ===");
            System.out.println("1 - Esfera");
            System.out.println("2 - Cubo");
            System.out.println("3 - Cilindro");
            System.out.println("4 - Pirâmide de base quadrada");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando programa...");
                break;
            }

            System.out.print("Digite a cor do sólido: ");
            String cor = sc.next();

            SolidoGeometrico solido = null;

            switch (opcao) {
                case 1 -> {
                    System.out.print("Informe o raio (m): ");
                    double r = sc.nextDouble();
                    solido = new Esfera(cor, r);
                }
                case 2 -> {
                    System.out.print("Informe a aresta (m): ");
                    double a = sc.nextDouble();
                    solido = new Cubo(cor, a);
                }
                case 3 -> {
                    System.out.print("Informe o raio (m): ");
                    double rc = sc.nextDouble();
                    System.out.print("Informe a altura (m): ");
                    double hc = sc.nextDouble();
                    solido = new Cilindro(cor, rc, hc);
                }
                case 4 -> {
                    System.out.print("Informe a aresta da base (m): ");
                    double ab = sc.nextDouble();
                    System.out.print("Informe a altura (m): ");
                    double hp = sc.nextDouble();
                    solido = new Piramide(cor, ab, hp);
                }
                default -> System.out.println("Opção inválida!");
            }

            if (solido != null) {
                System.out.println("Volume calculado: " + df.format(solido.volume()) + " m³");
            }
        }

        sc.close();
    }
}
