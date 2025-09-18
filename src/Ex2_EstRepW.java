import java.util.Scanner;

public class Ex2_EstRepW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor das coordenadas X e Y sucetivamente: (As coodenadas devem ser diferentes de 0.)");
        int x, y;
        x = sc.nextInt();
        y = sc.nextInt();
        while (x != 0 && y != 0) {
            if (x > 0 && y > 0) {
                System.out.println("1º quadrante.");
            }
            else if (x < 0 && y > 0) {
                    System.out.println("2º quadrante.");
            }
            else if (x < 0 && y < 0) {
                System.out.println("3º quadrante.");
            }
            else {
                System.out.println("4º quadrante.");
            }
            x = sc.nextInt();
            y = sc.nextInt();
        }

        sc.close();

        }
    }
