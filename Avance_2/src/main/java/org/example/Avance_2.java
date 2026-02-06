package org.example;
import javax.swing.JOptionPane;

public class Avance_2 {
    public static void main (String[] args){
        Avance_2 a = new Avance_2();
        //int[] numeros = a.arregloCeroADiecinueve();
        //int[] multiplos = a.multiplosDeCuatro();
        //System.out.println(a.saludos()[0]);
        //System.out.println(a.saludos()[1]);
        a.edadesYPromedio(5);
        //String[] naturaleza = a.naturalezaNumeros();
        //a.sumaDeArreglos();
    }

    public int[] arregloCeroADiecinueve() {
        int[] arreglo = new int[20];

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i] = i);
        }

        return arreglo;
    }

    public int[] multiplosDeCuatro() {
        int[] arreglo = new int[10];

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i] = i * 4);
        }
        return arreglo;
    }

    public String[] saludos() {
        String[] palabras = new String[2];
        palabras[0] = "hola";
        palabras[1] = "adios";
        return palabras;
    }

    public void edadesYPromedio(int cantidad) {

        int[] edades = new int[cantidad];
        int suma = 0;

        for (int i = 0; i < edades.length; i++) {
            edades[i] = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingresa la edad #" + (i + 1))
            );
            suma += edades[i];
        }

        double promedio = (double) suma / cantidad;

        JOptionPane.showMessageDialog(null,
                "Promedio de edades: " + promedio);
    }

    public String[] naturalezaNumeros() {

        String[] resultado = new String[10];

        for (int i = 0; i < resultado.length; i++) {

            int numero = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingresa número #" + (i + 1))
            );

            if (numero > 0) {
                resultado[i] = "Positivo";
            } else if (numero < 0) {
                resultado[i] = "Negativo";
            } else {
                resultado[i] = "Neutro";
            }
        }

        return resultado;
    }

    public void sumaDeArreglos() {

        double[] a = new double[5];
        double[] b = new double[5];
        double[] suma = new double[5];

        for (int i = 0; i < 5; i++) {
            a[i] = Double.parseDouble(
                    JOptionPane.showInputDialog("Arreglo A posición " + i)
            );

            b[i] = Double.parseDouble(
                    JOptionPane.showInputDialog("Arreglo B posición " + i)
            );

            suma[i] = a[i] + b[i];
        }

        String mensaje = "Resultados de la suma:\n";

        for (int i = 0; i < 5; i++) {
            mensaje += "Posición " + i + " = " + suma[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }
}
