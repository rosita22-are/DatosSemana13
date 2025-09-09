

package com.mycompany.datossemana13;


public class DatosSemana13 {

   
       

    // Método para calcular el promedio de un arreglo de temperaturas
    public static double promedio(double[]temperaturas) {
        double suma = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            suma += temperaturas[i];
        }
        return suma / temperaturas.length;
    }

    // Método principal
    public static void main(String[] args) {
        // Nombres de las ciudades
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};

        // Temperaturas de cada ciudad (4 semanas por ciudad)
        double[][] datosTemperaturas = {
            {12.5, 13.0, 12.8, 13.1},   // Quito
            {25.3, 26.1, 25.8, 26.0},   // Guayaquil
            {18.2, 18.5, 18.3, 18.6}    // Cuenca
        };

        // Arreglo para guardar los resultados
        double[] resultados = new double[ciudades.length];

        // Calcular promedios
        for (int i = 0; i < datosTemperaturas.length; i++) {
            resultados[i] = promedio(datosTemperaturas[i]);
        }

        // Mostrar resultados
        for (int i = 0; i < resultados.length; i++) {
            System.out.println("El promedio de " + ciudades[i] + " es: " + resultados[i] + " °C");
        }
    }
} ;
    

