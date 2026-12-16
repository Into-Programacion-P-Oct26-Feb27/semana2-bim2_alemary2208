/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

/**
 *
 * @author reroes
 */
public class Ejemplo011 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java

        // arreglo de tipo entero
        int[] arreglo1 = new int[5];

        // arreglo de tipo double
        double[] arreglo2 = new double[5];

        // arreglo de tipo char
        char[] arreglo3 = new char[5];

        // arreglo de tipo String
        String[] arreglo4 = new String[5];
        
        // arreglo de tipo boleano
        boolean[] arreglo5 = new boolean[5];
        
        int tamanio = arreglo1.length;
        /*el .length hace que la variable valga lo mismo que el ultimo elemento de 
        la variable donde se declaro el numero de elementos en arreglos unidimensionales
        */
        
        System.out.printf("%d\n", tamanio);
    }

}
