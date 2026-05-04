package Lista_PARA;
import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double maior = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º valor: ");
            double atual = leitor.nextDouble();

            if (i == 1 || atual > maior) {
                maior = atual;
            }
        }
        System.out.println("O maior valor digitado foi: " + maior);
        leitor.close();
    }
}
