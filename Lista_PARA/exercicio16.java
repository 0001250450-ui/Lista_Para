package Lista_PARA;
import java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1 = 0, n2 = 1;
        System.out.print("Fibonacci: " + n1 + " " + n2);
        for (int i = 3; i <= 10; i++) {
            int n3 = n1 + n2;
            System.out.print(" " + n3);
            n1 = n2;
            n2 = n3;
        }
        System.out.println();
        leitor.close();
    }
}