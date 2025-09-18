import java.util.Scanner;

public class Ex3_EstCon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int x = sc.nextInt();
        System.out.print("Digite outro número inteiro: ");
        int y = sc.nextInt();
        if ((x % y == 0) || (y % x == 0))  {
            System.out.println("Os números que você digitou são múltiplos entre si.");
        }
        else {
            System.out.println("Os números que você digitou não são múltiplos entre si.");
        }
        sc.close();
    }
}
