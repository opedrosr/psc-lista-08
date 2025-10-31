import java.util.Scanner;

public class SomaImposto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o custo do item: ");
        double custo = sc.nextDouble();
        System.out.print("Digite a taxa de imposto (%): ");
        double taxa = sc.nextDouble();
        custo = somaImposto(taxa, custo);
        System.out.println("Custo com imposto: " + custo);
        sc.close();
    }

    public static double somaImposto(double taxaImposto, double custo) {
        return custo + (custo * taxaImposto / 100);
    }
}
