package Lista_PARA;
import java.util.Scanner;

public class exercicio19 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        for (int i = 10; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("Lançamento autorizado!");
        leitor.close();
    }
}
