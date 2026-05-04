package Lista_PARA;
import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int contador = 0;
        for (int i = 1; i <= 8; i++) {
            System.out.print("Digite o " + i + "º número: ");
            if (leitor.nextDouble() > 50) {
                contador++;
            }
        }
        System.out.println("Quantidade de números maiores que 50: " + contador);
        leitor.close();
    }
}

