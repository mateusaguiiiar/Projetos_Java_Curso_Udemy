import java.util.Scanner;

public class Ex3_EstRepW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, g, d, p;
        a = g = d = 0;
        System.out.print("Informe o seu produto de preferência: ");
        p = sc.nextInt();
        while (p != 4) {
            if (p == 1) {
                a += 1;
            }
            else if (p == 2) {
                g += 1;
            }
            else if (p == 3) {
                d += 1;
            }
            else {
                System.out.println("Digite uma opção válida.");
            }
            p = sc.nextInt();
        }
        System.out.println("Muito obrigado por responder!");
        System.out.println("Álcool: " + a);
        System.out.println("Gasolina: " + g);
        System.out.println("Diesel: " + d);
        sc.close();
    }
}
