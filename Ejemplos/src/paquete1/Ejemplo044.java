/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        // arreglo de tipo entero
        // int[] arreglo1 = new int[5];
        int suma = 0;
        int[] arreglo1 = new int[5];
        double prom;
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        int valor;
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingrese un valor por favor entre el 18 y 60, sino se pondra automaticamente 17:");
            valor = entrada.nextInt();

            if (valor >= 18 && valor <= 60) {
                arreglo1[i] = valor;
            } else {
                arreglo1[i] = 17;
            }
        }
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }
        prom = (double) suma / arreglo1.length;
        /*el (double) dentro del calculo del prom sirve para que las variable suma y arreglo1 se comporten como 
        variables double en vez de int que es su verdadera declaracion
         */
        acumulador = String.format("%sLa suma total es: %d\n",
                acumulador, suma);
        acumulador = String.format("%sEl promedio total es: %.1f\n",
                acumulador, prom);
        System.out.printf("%s\n",
                acumulador);

    }

}
