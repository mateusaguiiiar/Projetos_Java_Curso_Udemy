import java.util.Scanner;

public class Ex5_EstRepF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número que você quer saber o fatorial: ");
        int n = sc.nextInt();
        int fat = 1;
        for (int i=1; i<=n; i++) {
            fat *= i;
        }
        System.out.println("O fatorial de "+ n+ " é " + fat);
        sc.close();
    }
}
