import java.util.Scanner;

public class Ex4_EstCon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o horário em que o jogo começou: ");
        int hi, hf;
        hi = sc.nextInt();
        System.out.print("Digite o horário em que o jogo terminou: ");
        hf = sc.nextInt();
        int toth;
        if (hi < hf) {
            toth = hf - hi;
        }
        else {
            toth = 24 - hi + hf;
        }
            System.out.println("Os jogo durou " + toth + " horas.");

        sc.close();
    }
}
