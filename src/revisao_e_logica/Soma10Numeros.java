package revisao_e_logica;

import java.util.Scanner;

public class Soma10Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;

        System.out.println("Insira 10 valores:");
        for (int i = 0; i < 10; i++) {
            int num = sc.nextInt();
            soma += num;
        }
        System.out.println("S: " + soma);

    }
}
