package Lista_PARA;
import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int pares = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            if (leitor.nextInt() % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Total de números pares: " + pares);
        leitor.close();
    }
}


