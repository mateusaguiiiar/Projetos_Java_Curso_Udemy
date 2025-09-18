import java.util.Scanner;

public class Ex1_EstCon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int x = sc.nextInt();
        if (x > 0) {
            System.out.println("NÃO NEGATIVO");
        }
        else {
            System.out.println("NEGATIVO");
        }
        sc.close();
    }
}
