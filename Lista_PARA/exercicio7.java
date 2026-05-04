package Lista_PARA;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor de N: ");
        int n = leitor.nextInt();
        int soma = 0;
        for (int i = 1; i <= n; i++) {
            soma += i;
        }
        System.out.println("A soma de 1 até " + n + " é: " + soma);
        leitor.close();
    }
}