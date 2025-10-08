package revisao_e_logica;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int primeiro = 0;
        int segundo = 1;
        int fibonacci;


        System.out.print("Quantidade de Termos: ");
        int n = scan.nextInt();
        System.out.print(segundo + " ");
        for (int i = 1; i < n; i++) {
            fibonacci = primeiro + segundo;
            primeiro = segundo;
            segundo = fibonacci;
            System.out.print(fibonacci + " ");

        }

    }
}
