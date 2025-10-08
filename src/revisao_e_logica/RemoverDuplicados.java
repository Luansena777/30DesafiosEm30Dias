package revisao_e_logica;

import java.util.HashSet;
import java.util.Set;

public class RemoverDuplicados {
    public static void main(String[] args) {
        int[] array = {2, 5, 8, 10, 2, 23, 2, 4, 5, 8, 8};

        Set<Integer> semRepetidos = new HashSet<>();
        for (int i = 0; i < array.length; i++) {
            semRepetidos.add(array[i]);
        }

        System.out.println(semRepetidos.toString());
    }
}
