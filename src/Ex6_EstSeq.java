import java.util.Scanner;
import java.util.Locale;

public class Ex6_EstSeq {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A, B, C, areatri, areaci, areatrap, arearet, areaquad, pi=3.14159;
        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        areatri = (A * C) / 2;
        areaci = Math.pow(C, 2) * pi;
        areatrap = ((A + B) * C) / 2;
        areaquad = Math.pow(B, 2);
        arearet = A * B;

        System.out.printf("TRIÂNGULO: %.3f%n", areatri);
        System.out.printf("CÍRCULO: %.3f%n", areaci);
        System.out.printf("TRAPÉZIO: %.3f%n", areatrap);
        System.out.printf("QUADRADO: %.3f%n", areaquad);
        System.out.printf("RETÂNGULO: %.3f%n", arearet);

        sc.close();
    }
}
