package Lista_PARA;
import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double somaPositivos = 0;
        for (int i = 1; i <= 6; i++) {
            System.out.print("Digite o " + i + "º número: ");
            double num = leitor.nextDouble();
            if (num > 0) {
                somaPositivos += num;
            }
        }
        System.out.println("Soma dos números positivos: " + somaPositivos);
        leitor.close();
    }
}
