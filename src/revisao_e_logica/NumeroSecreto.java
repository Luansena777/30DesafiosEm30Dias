package revisao_e_logica;

import java.util.Random;
import java.util.Scanner;

public class NumeroSecreto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean acertar = false;

        Random random = new Random();
        int num_random = random.nextInt(10);

        while (!acertar) {
            System.out.println("Adivinhe o numero: ");
            int tentativa = sc.nextInt();

            if (tentativa == num_random) {
                System.out.println("Parabens! Voce Acertou!");
                acertar = true;
            } else if (tentativa > num_random) {
                System.out.println("Tentativa com valor maior que o numero sorteado.");
            } else {
                System.out.println("Tentativa com valor menor que o numero sorteado.");
            }
        }
    }
}
