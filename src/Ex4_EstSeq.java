import java.util.Scanner;
import java.util.Locale;

public class Ex4_EstSeq {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int nf, nht;
        double vht, s;

        nf = sc.nextInt();
        nht = sc.nextInt();
        vht = sc.nextDouble();
        s = nht * vht;

        System.out.println("NUMBER = " + nf);
        System.out.printf("SALARY = %.2f%n", s);

        sc.close();
    }
}
