package revisao_e_logica;

public class ConversorMoeda {
    public static void main(String[] args) {
        real_DolarAmericano(50);
        real_Euro(50);
        real_PesoArgentino(50);
    }

    public static void real_DolarAmericano(double real) {
        double dolar = real / 5.42; //Cotacao dolar 06/09/25
        System.out.println("--- Real para Dolar  ---");
        System.out.printf("R$%.2f equivalem a $%.2f\n", real, dolar);
    }

    public static void real_Euro(double real) {
        double dolar = real / 9.23; //Cotacao euro 06/09/25
        System.out.println("--- Real para Euro ---");
        System.out.printf("R$%.2f equivalem a \u20AC%.2f\n", real, dolar);
    }

    public static void real_PesoArgentino(double real) {
        double dolar = real * 251.79; //Cotacao peso argentino 06/09/25
        System.out.println("--- Real para Peso Argentino ---");
        System.out.printf("R$%.2f equivalem a $%.2f\n", real, dolar);
    }


}
