package Lista_PARA;
import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double menor = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º valor: ");
            double atual = leitor.nextDouble();

            if (i == 1 || atual < menor) {
                menor = atual;
            }
        }
        System.out.println("O menor valor digitado foi: " + menor);
        leitor.close();
    }
}