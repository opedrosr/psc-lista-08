import java.util.Scanner;

public class Qtres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        System.out.print("Digite o terceiro número: ");
        int c = sc.nextInt();
        int resultado = soma(a, b, c);
        System.out.println("Soma: " + resultado);
        sc.close();
    }

    public static int soma(int x, int y, int z) {
        return x + y + z;
    }
}
