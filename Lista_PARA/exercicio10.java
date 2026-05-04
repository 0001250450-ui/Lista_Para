package Lista_PARA;
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double soma = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número: ");
            soma += leitor.nextDouble();
        }
        System.out.println("Média: " + (soma / 5));
        leitor.close();
    }
}