package fes.aragon.modelo;


import java.util.HashSet;

public class Version2 {
    public static void ejecutar(int[] arreglo, int K) {
        boolean encontrado = false;
        HashSet<Integer> set = new HashSet<>();

        for (int num : arreglo) {
            int complemento = K - num;
            if (set.contains(complemento)) {
                System.out.println("Par encontrado: " + num + " + " + complemento + " = " + K);
                encontrado = true;
            }
            set.add(num);
        }

        if (!encontrado) {
            System.out.println("No existe ningun par que sume " + K);
        }
    }
}