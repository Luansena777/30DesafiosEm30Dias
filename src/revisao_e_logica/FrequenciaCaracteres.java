package revisao_e_logica;

import java.util.HashMap;
import java.util.Map;

public class FrequenciaCaracteres {
    public static void main(String[] args) {
        String palavra = "Aquele que luta contra monstros deve cuidar para não se tornar um monstro. " +
                "E se você olhar fixamente para o abismo, o abismo também olha para você.".toUpperCase();

        char[] charArray = palavra.toCharArray();

        Map<Character, Integer> frequencia = new HashMap<>();

        for (char c : charArray) {
            if (c == ' ') {
                continue;
            }

            if (frequencia.containsKey(c)) {
                frequencia.put(c, frequencia.get(c) + 1);
            } else {
                frequencia.put(c, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frequencia.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

    }
}
