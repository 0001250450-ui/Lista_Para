package Lista_PARA;
import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int aprovados = 0, reprovados = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Nota do aluno " + i + ": ");
            double nota = leitor.nextDouble();

            if (nota >= 7) aprovados++;
            else reprovados++;
        }
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        leitor.close();
    }
}