package revisao_e_logica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaiorMenorLista {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(4, 6, 17, 18, 24, 36, 61, 72, 83, 91, 2));

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (Integer num : nums) {
            if (num < menor) menor = num;
            if (num > maior) maior = num;
        }

        System.out.println(maior);
        System.out.println(menor);
    }

}
