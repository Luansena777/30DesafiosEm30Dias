package revisao_e_logica;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a numero da tabuada desejada: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            int s = n * i;
            if (i != 10){
                System.out.printf("%d  x  %d = %d\n",n,i,s);
            }else {
                System.out.printf("%d  x %d = %d\n",n,i,s);
            }

        }
    }
}
