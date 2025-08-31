package semana_1_revisao_e_consolidação_da_logica;

import java.util.Scanner;

/*
Dia 1 – Calculadora Basica
Crie um programa que permita ao usuário escolher operações:
soma, subtração, multiplicação, divisão, potência, raiz quadrada e porcentagem.
 */
public class Calculadora {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao;
        double num1, num2, result;

        do {
            System.out.println("=== Calculadora ===");
            System.out.println("Escolha a operação:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Potência");
            System.out.println("6 - Raiz Quadrada");
            System.out.println("7 - Porcentagem");
            System.out.println("0 - Sair");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1: //Soma
                    System.out.print("Digite o primeiro número: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    num2 = scan.nextDouble();
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;
                case 2: //Subtração
                    System.out.print("Digite o primeiro número: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    num2 = scan.nextDouble();
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;
                case 3: //Multiplicação
                    System.out.print("Digite o primeiro número: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    num2 = scan.nextDouble();
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;
                case 4: //Divisão
                    System.out.print("Digite o numerador: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite o denominador: ");
                    num2 = scan.nextDouble();
                    if (num2 == 0) {
                        System.out.println("Divisor nao pode ser zero");
                        break;
                    }
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                    break;
                case 5: //Potenciação
                    System.out.print("Digite a base: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite o expoente: ");
                    num2 = scan.nextDouble();
                    result = Math.pow(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 6: //Raiz Quadrada
                    System.out.print("Digite o número: ");
                    num1 = scan.nextDouble();
                    if (num1 < 0) {
                        System.out.println("Número negativo não possui raiz real");
                    }
                    result = Math.sqrt(num1);
                    System.out.println("Result: " + result);
                    break;
                case 7: //Porcentagem
                    System.out.print("Digite o valor: ");
                    num1 = scan.nextDouble();
                    System.out.print("Digite a porcentagem (%): ");
                    num2 = scan.nextDouble();
                    result = (num1 * (num2 / 100));
                    System.out.println(num2 + "% de " + num1 + " = " + result);
                    break;
                case 0: {
                    System.out.println("Finalizando o programa...");
                    break;
                }
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);

    }
}
