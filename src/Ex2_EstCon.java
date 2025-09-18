import java.util.Scanner;

public class Ex2_EstCon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int x = sc.nextInt();
        if (x % 2 == 0) {
            System.out.println("O número que você digitou é par.");
        }
        else {
            System.out.println("O número que você digitou é ímpar.");
        }
        sc.close();
    }
}