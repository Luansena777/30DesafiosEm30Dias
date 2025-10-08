package revisao_e_logica;

import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Insira um valor maior que 0");
            return;
        } else if (n % 2 == 0) {
            System.out.printf("O número %d Par", n);
        } else {
            System.out.printf("O número %d Ímpar", n);
        }

    }
}
