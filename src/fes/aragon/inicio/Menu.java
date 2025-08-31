package fes.aragon.inicio;

import fes.aragon.modelo.Version1;
import fes.aragon.modelo.Version2;

import java.util.HashSet;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.print("\nEjemplo de prueba:" +
                    "\n*5 numeros para el arreglo" +
                    "\n*2, 4, 7, 11, 15" +
                    "\n*valor de k=9");
            System.out.print("\n ");

            System.out.println("\n--- MENU ---");
            System.out.println("1. Version 1 (Doble for)");
            System.out.println("2. Version 2 (HashSet)");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");





            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                case 2:
                    System.out.print("Cuantos numeros quieres en el arreglo? ");
                    int n = sc.nextInt();
                    int[] arreglo = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Ingresa el numero " + (i+1) + ": ");
                        arreglo[i] = sc.nextInt();
                    }

                    System.out.print("Ingresa el valor de K: ");
                    int K = sc.nextInt();

                    if (opcion == 1) {
                        Version1.ejecutar(arreglo, K);
                    } else {
                        Version2.ejecutar(arreglo, K);
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 3);

        sc.close();
    }
}