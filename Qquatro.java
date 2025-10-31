import java.util.Scanner;

public class Qquatro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        char resultado = verificar(num);
        System.out.println("Resultado: " + resultado);
        sc.close();
    }

    public static char verificar(int x) {
        if (x > 0) return 'P';
        else return 'N';
    }
}
