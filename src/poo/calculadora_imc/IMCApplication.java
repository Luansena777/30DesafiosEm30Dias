package poo.calculadora_imc;

import poo.calculadora_imc.model.Atleta;
import poo.calculadora_imc.model.DetalheIMC;
import poo.calculadora_imc.model.Pessoa;
import poo.calculadora_imc.service.CalculadoraIMCService;
import poo.calculadora_imc.service.Service;

public class IMCApplication {
    public static void main(String[] args) {
        Service service = new Service();
        CalculadoraIMCService imcService = new CalculadoraIMCService();

        Pessoa p1 = service.cadastrarPessoa("Luan", 1.75D, 60D);
        Pessoa p2 = service.cadastrarPessoa("Maria", 1.58D, 70D);
        Pessoa p3 = service.cadastrarPessoa("Paulo", 1.65D, 72D);

        Atleta a1 = service.cadastrarAtleta("Marcos", 1.65D, 72D, "Musculação");

        service.exibirPessoas();

        System.out.println("===========================");

        DetalheIMC IMCPessoa1 = imcService.calcularIMC(p1);
        DetalheIMC IMCPessoa2 = imcService.calcularIMC(p2);
        DetalheIMC IMCPessoa3 = imcService.calcularIMC(p3);

        DetalheIMC IMCPessoa34 = imcService.calcularIMC(a1);

        imcService.exibirHistorico();

    }
}
