import java.util.Locale;
import java.util.Scanner;

public class Ex3_EstRepF {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de médias que você quer calcular: ");
        int n = sc.nextInt();
        double x, y, z;
        for (int i=0; i<n; i++) {
            System.out.print("Digite o primeiro valor: ");
            x = sc.nextDouble();
            System.out.print("Digite o segundo valor: ");
            y = sc.nextDouble();
            System.out.print("Digite o terceiro valor: ");
            z = sc.nextDouble();
            double m = (2 * x + 3 * y + 5 * z) / 10;
            System.out.printf("A média dos três valores foi: %.1pf%n", m);
        }
        sc.close();
    }
}
