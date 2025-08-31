package fes.aragon.modelo;

public class Version1 {
    public static void ejecutar(int[] arreglo, int K) {
        boolean encontrado = false;

        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i + 1; j < arreglo.length; j++) {
                if (arreglo[i] + arreglo[j] == K) {
                    System.out.println("Par encontrado: " + arreglo[i] + " + " + arreglo[j] + " = " + K);
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("No existe ningun par que sume " + K);
        }
    }
}