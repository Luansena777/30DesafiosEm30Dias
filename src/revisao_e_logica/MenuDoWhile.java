package revisao_e_logica;

import java.util.Scanner;

public class MenuDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean sair = false;

        do {
            System.out.println("Digite o numero da ação desejada.");
            System.out.println("1. Exibir");
            System.out.println("2. Adicionar");
            System.out.println("3. Atualizar");
            System.out.println("4. Excluir");
            System.out.println("0. sair");
            int menu   = sc.nextInt();
            if (menu == 0){
                sair = true;
                System.out.println("Finalizando...");
            }
        }while (!sair);
    }
}
