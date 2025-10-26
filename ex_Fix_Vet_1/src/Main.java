import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de números que você vai digitar: ");
        int N = sc.nextInt();

        int[] vect = new int[N];

        for (int i=0; i< vect.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            vect[i] = sc.nextInt();
        }

        System.out.println("Os números negativos digitados foram: ");
        for (int i=0; i<N; i++) {
            if (vect[i] < 0) {
                System.out.printf("%d\n", vect[i]);
            }
        }

        sc.close();

    }
}
