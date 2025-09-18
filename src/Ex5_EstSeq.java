import java.util.Locale;
import java.util.Scanner;

public class Ex5_EstSeq {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int cod1, cod2, qtd1, qtd2;
        double p1, p2, preço;

        cod1 = sc.nextInt();
        qtd1 = sc.nextInt();
        p1 = sc.nextDouble();

        cod2 = sc.nextInt();
        qtd2 = sc.nextInt();
        p2 = sc.nextDouble();

        preço = qtd1 * p1 + qtd2 * p2;
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", preço);
        sc.close();
    }
}
