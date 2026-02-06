package org.utfv;
import javax.swing.*;
public class Cursos {
    public static void main (String []args) {
        int personas = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la cantidad de asistentes"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el costo por asistente"));
        JOptionPane.showMessageDialog(null, "Pago original: "+(personas*precio)+"\nDescuento: "+((personas*precio)*.12)+"\nPago final: "+(personas*precio)*.88);
    }
}
