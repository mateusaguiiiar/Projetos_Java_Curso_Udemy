import java.util.Scanner;
import java.util.Locale;

public class Ex2_EstSeq {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double r, A, pi = 3.14159;
        r = sc.nextDouble();
        A = pi * Math.pow(r, 2);
        System.out.printf("A = %.4f%n", A);

        sc.close();
    }
}
