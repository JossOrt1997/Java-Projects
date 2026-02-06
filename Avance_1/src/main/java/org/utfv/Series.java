package org.utfv;

public class Series {
    public static void main(String args[]){
        Series s = new Series();
        //s.serie_4_a_40();
        //s.serie_100_a_70();
        //s.tabla_multiplicar(3);
        s.serie_entre_dos(7,9);
    }
    public void serie_4_a_40() {
        for (int i = 4; i <= 40; i += 2) {
            System.out.println(i);
        }
    }
    public void serie_100_a_70() {
        for (int i = 100; i >= 70; i--) {
            System.out.println(i);
        }
    }
    public void tabla_multiplicar(int numero) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " * " + i + " = " + (numero * i));
        }
    }
    public void serie_entre_dos(int a, int b) {
        int menor = Math.min(a, b);
        int mayor = Math.max(a, b);
        System.out.println("Menor = " + menor);
        System.out.println("Mayor = " + mayor);
        for (int i = menor; i <= mayor; i++) {
            System.out.println(i);
        }
    }
}
