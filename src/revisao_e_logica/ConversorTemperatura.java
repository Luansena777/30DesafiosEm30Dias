package revisao_e_logica;

import java.util.Locale;

public class ConversorTemperatura { ;
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        fahrenheit_Celsius(50);
        fahrenheit_Kelvin(50);

        System.out.println();

        celsius_Fahrenheit(10);
        celsius_Kelvin(10);

        System.out.println();

        kelvin_celsius(283.15);
        kelvin_Fahrenheit(283.15);
    }

    //Farenheit
    public static void fahrenheit_Celsius(double f) {
        double c = (f - 32) / 1.8;
        System.out.println("--- Fahrenheit para Celsius ---");
        System.out.printf(f + "°F equivale a %.1f°C\n", c);
    }

    public static void fahrenheit_Kelvin(double f) {
        double k = (f - 32) * 5/9 + 273.15;
        System.out.println("--- Fahrenheit para Kelvin ---");
        System.out.printf(f + "°F equivale a %.2f°C\n", k);
    }

    //Celsius
    public static void celsius_Fahrenheit(double c) {
        double f = (c * 1.8) + 32;
        System.out.println("--- Celsius para Farenheit ---");
        System.out.printf(c + "°C equivale a %.2f°F\n", f);
    }

    public static void celsius_Kelvin(double c) {
        double k = c + 273.15;
        System.out.println("--- Celsius para Kelvin ---");
        System.out.printf(c + "°C equivale a %.2f°K\n", k);
    }

    //Kelvin
    public static void kelvin_celsius(double k) {
        double c = k - 273.15;
        System.out.println("--- Kelvin para Celsius ---");
        System.out.printf(k + "°K equivale a %.1f°C\n", c);
    }

    public static void kelvin_Fahrenheit(double k) {
        double f = (k - 273.15) * 1.8 + 32;
        System.out.println("--- Kelvin para Farenheit ---");
        System.out.printf(k + "°K equivale a %.2f°C\n", f);
    }
}
