package org.utfv;


import javax.swing.*;

public class Repaso_1 {

    public static void main(String[] args) {

        Repaso_1 e = new Repaso_1();
        //ejemplo1
        //System.out.println(e.sumar_numeros());
        //ejemplo2
        //System.out.println(e.contar_mayores_100());
        //ejemplo3
        //e.validarEdad(17);
        //e.validarEdad(20);
        //ejemplo4
        //e.votacion(-17);
        //e.votacion(20);
        //ejemplo5
        //e.vocales('a');
        //e.vocales('b');
        //ejemplo6
        //e.repite();
        //ejemplo7
        //e. repite_while2();
        //ejemplo8
        e.repite_do_while();
        //ejemplo9
        //e.ciclo_do_while2();
    }




    /*EJEMPLO 1*/

    int sumar_numeros(){
    int acumulador=0, num=0;
        for(int x=1;x<=5;x++)
    {
        num=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el número"+x));

        acumulador=acumulador+num;
    }
    return acumulador;
    }


    /*EJEMPLO 2*/

    int contar_mayores_100(){
        int contador=0, num=0;
        for(int x=1;x<=5;x++)
    {
            num=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el número"+x));

        if(num>100){
        contador=contador+1; }
        }
    return contador;
    }

    /*EJEMPLO 3*/
    void validarEdad( int e) {
        if (e>=18){
            System.out.println("Eres mayor de edad");}
        else{
            System.out.println("Eres menor de edad"); }
    }

    /*EJEMPLO 4*/
    void votacion( int e) {
        if (e>=1 && e<=100)
    {
        if (e>=18)
    {
        System.out.println("Puede votar"); }
        else{
            System.out.println("No puede votar"); }}
        else{
            System.out.println("Edad incorrecta"); }
    }
    /*EJEMPLO 5*/
    void vocales (char letra){
        switch (letra) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(letra+" es vocal");
                break;
            case 'b':
            case 'c':
            case 'd':
            case 'f':
                System.out.println(letra+" es consonante");
                break;
            default:
                System.out.println(" no es letra");
                break;
        }
    }

    /*EJEMPLO 6*/
    void repite (){
        int a;
        String nombre = "Alejandro";
            for (a=0;a<5;a++){
                System.out.println("Hola "+ nombre);}
    }
    /*EJEMPLO 7*/
    void repite_while2(){
        int op=1;
        while (op==1) {
            System.out.println("Alejandro");
            op=Integer.parseInt(JOptionPane.showInputDialog(null, "Deseas imprimir nuevamente? \n 1-.Si \n 2-. No"));
        }
    }
    /*EJEMPLO 8*/
    void repite_do_while(){
        int x=0;
        do{
            String nombre = "Alejandro";
            System.out.println("Hola "+ nombre);
            x=x+1;
        }
        while(x<5);
    }
    /*EJEMPLO 9*/
    void ciclo_do_while2(){
        int op=0;
        do{
            System.out.println("Alejandro");
            op=Integer.parseInt(JOptionPane.showInputDialog(null, "Deseas imprimir nuevamente? \n 1-.Si \n 2-. No"));

        } while (op==1) ;
    }
}