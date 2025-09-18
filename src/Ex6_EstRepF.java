import java.util.Scanner;

public class Ex6_EstRepF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro e o programa vai dizer quais são seus divisores: ");
        int n = sc.nextInt();
        for (int i=1; n>=i; i++) {
            if (n % i == 0) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
