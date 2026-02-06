package org.utfv;

public class Repaso {
    public static void main(String [] args){
        Repaso r = new Repaso();
        //r.mayor_a_100(90);
        //r.menor_a_10(11);
        //r.iguales(7, 7);
        //r.naturaleza_del_valor(2);
        //r.define_sexo('F');
        r.especialidad_TIC('R');
    }
    public void mayor_a_100(int numero) {
        if (numero > 100) {
            System.out.println("Mayor a 100");
        } else {
            System.out.println("Menor o igual a 100");
        }
    }

    public void menor_a_10(int numero) {
        if (numero < 10) {
            System.out.println("Menor a 10");
        } else {
            System.out.println("Mayor o igual a 10");
        }
    }

    public void iguales(int a, int b) {
        if (a == b) {
            System.out.println("Son iguales");
        } else {
            System.out.println("Distintos");
        }
    }

    public void naturaleza_del_valor(int numero) {
        if (numero == 0) {
            System.out.println("Neutro");
        } else if (numero > 0) {
            System.out.println("Positivo");
        } else {
            System.out.println("Negativo");
        }
    }

    public void define_sexo(char sexo) {
        switch (sexo) {
            case 'F':
                System.out.println("ID: F --- Femenino");
                break;
            case 'M':
                System.out.println("ID: M --- Masculino");
                break;
            default:
                System.out.println("Sexo Indefinido");
        }
    }

    public void especialidad_TIC(char clave) {
        switch (clave) {
            case 'S':
                System.out.println("Sistemas Informaticos");
                break;
            case 'R':
                System.out.println("Redes y Telecomunicaciones");
                break;
            case 'D':
                System.out.println("Diseño Digital");
                break;
            default:
                System.out.println("No existe especialidad");
        }
    }
}