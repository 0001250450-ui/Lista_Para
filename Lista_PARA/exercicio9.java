package Lista_PARA;
import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número para calcular o fatorial: ");
        int n = leitor.nextInt();
        long fatorial = 1;

        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println("O fatorial de " + n + " é: " + fatorial);
        leitor.close();
    }
}
