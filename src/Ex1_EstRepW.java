import java.util.Scanner;

public class Ex1_EstRepW {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a senha: ");
        int x = sc.nextInt();
        while (x != 2002) {
            System.out.println("Senha incorreta, tente novamente: ");
            x = sc.nextInt();
        }
        System.out.println("Acesso permitido.");

        sc.close();
    }
}
