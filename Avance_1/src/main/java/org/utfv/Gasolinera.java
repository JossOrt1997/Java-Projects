package org.utfv;
import javax.swing.*;
public class Gasolinera {
    public static void main (String []args) {
        double litros = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese la cantidad de galones a despachar"));
        JOptionPane.showMessageDialog(null, "Total de litros: "+(litros*3.7)+"\nTotal a pagar: "+((litros*3.7)*13.75));
    }
}
