import java.util.Locale;
import java.util.Scanner;

public class Ex4_EstRepF {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de pares de números que o programa vai ler: ");
        int n =sc.nextInt();
        double x, y;
        for (int i=0; i<n; i++) {
            System.out.print("Digite dois valores: ");
            x = sc.nextDouble();
            y = sc.nextDouble();
            double z = x/y;
            if (y==0) {
                System.out.println("Divisão impossível. ");
            }
            else {
                System.out.printf("A divisão dos números digitados é %.2f%n", z);
            }
        }
        sc.close();
    }
}
