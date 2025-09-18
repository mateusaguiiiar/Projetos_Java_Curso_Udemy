import java.util.Scanner;
import java.util.Locale;

public class Ex5_EstCon {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int cod, qtd;
        double preçotot;
        System.out.print("Digite o código do produto: ");
        cod = sc.nextInt();
        System.out.print("Digite a quantidade de produtos: ");
        qtd = sc.nextInt();
        if (cod == 1) {
            preçotot = qtd * 4.0;
        }
        else if (cod == 2) {
            preçotot = qtd * 4.5;
        }
        else if (cod == 3) {
            preçotot = qtd * 5.0;
        }
        else if (cod == 4) {
            preçotot = qtd * 2.0;
        }
        else {
            preçotot = qtd * 1.5;
        }

        System.out.printf("Total da compra: R$%.2f%n ", preçotot);

        sc.close();
    }
}
