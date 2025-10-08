package revisao_e_logica;

import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira o valor inicial da contagem: ");
        int num = sc.nextInt();

        for (int i = num; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("Fim!");
    }
}
