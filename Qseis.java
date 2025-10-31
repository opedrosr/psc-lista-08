import java.util.Scanner;

public class Qseis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            System.out.print("Digite a hora (0-23): ");
            int hora = sc.nextInt();
            System.out.print("Digite os minutos (0-59): ");
            int minuto = sc.nextInt();
            char ampm = 'A';
            int hora12 = converterHora(hora, minuto);
            if (hora >= 12) ampm = 'P';
            mostrarHora(hora12, minuto, ampm);
            System.out.print("Deseja converter outra hora? (s/n): ");
            repetir = sc.next().toLowerCase().charAt(0);
        } while (repetir == 's');
        sc.close();
    }

    public static int converterHora(int hora, int minuto) {
        if (hora == 0) return 12;
        if (hora > 12) return hora - 12;
        return hora;
    }

    public static void mostrarHora(int hora, int minuto, char ampm) {
        System.out.printf("Hora convertida: %d:%02d %s.M.\n", hora, minuto, ampm);
    }
}
