package Lista_PARA;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor de N: ");
        int n = leitor.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }
        leitor.close();
    }
}