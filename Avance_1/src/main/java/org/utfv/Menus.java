package org.utfv;

import javax.swing.JOptionPane;

public class Menus {

    public static void main(String[] args) {

        Menus menu = new Menus();
        int opcion;

        do {
            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "MENU PRINCIPAL\n" +
                                    "1 Operaciones basicas\n" +
                                    "2 Area del cuadrado\n" +
                                    "3 Area del rectangulo\n" +
                                    "4 Area del triangulo\n" +
                                    "5 Area del circulo\n" +
                                    "0 Salir"
                    )
            );

            switch (opcion) {
                case 1:
                    menu.operacionesBasicas();
                    break;

                case 2:
                    menu.areaCuadrado();
                    break;

                case 3:
                    menu.areaRectangulo();
                    break;

                case 4:
                    menu.areaTriangulo();
                    break;

                case 5:
                    menu.areaCirculo();
                    break;

                case 0:
                    JOptionPane.showMessageDialog(null, "Programa finalizado, gracias");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }

        } while (opcion != 0);
    }

    public void operacionesBasicas() {

        int opcion;
        double a, b, resultado;

        do {
            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "OPERACIONES BASICAS\n" +
                                    "1. Suma\n" +
                                    "2. Resta\n" +
                                    "3. Multiplicacion\n" +
                                    "4. Division\n" +
                                    "0. Regresar"
                    )
            );

            if (opcion >= 1 && opcion <= 4) {

                a = Double.parseDouble(
                        JOptionPane.showInputDialog("Ingresa el primer numero"));
                b = Double.parseDouble(
                        JOptionPane.showInputDialog("Ingresa el segundo numero"));

                switch (opcion) {
                    case 1:
                        resultado = a + b;
                        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                        break;

                    case 2:
                        resultado = a - b;
                        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                        break;

                    case 3:
                        resultado = a * b;
                        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                        break;

                    case 4:
                        if (b != 0) {
                            resultado = a / b;
                            JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                        } else {
                            JOptionPane.showMessageDialog(null, "No se puede dividir entre 0");
                        }
                        break;
                }
            }

        } while (opcion != 0);
    }

    public void areaCuadrado() {
        double lado = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa el lado del cuadrado"));
        double area = lado * lado;

        JOptionPane.showMessageDialog(null, "Area del cuadrado: " + area);
    }

    public void areaRectangulo() {
        double base = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa la base"));
        double altura = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa la altura"));

        double area = base * altura;
        JOptionPane.showMessageDialog(null, "Area del rectangulo: " + area);
    }

    public void areaTriangulo() {
        double base = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa la base"));
        double altura = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa la altura"));

        double area = (base * altura) / 2;
        JOptionPane.showMessageDialog(null, "Area del triangulo: " + area);
    }

    public void areaCirculo() {
        double radio = Double.parseDouble(
                JOptionPane.showInputDialog("Ingresa el radio"));

        double area = Math.PI * radio * radio;
        JOptionPane.showMessageDialog(null, "Area del circulo: " + area);
    }
}
