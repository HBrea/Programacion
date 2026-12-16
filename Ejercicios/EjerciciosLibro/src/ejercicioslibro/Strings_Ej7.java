/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class Strings_Ej7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String cadena1;
        String cadena2;
        
        System.out.print("Escribe el primer texto: ");
        cadena1 = sc.nextLine().toLowerCase();
        System.out.print("Escribe el segundo texto: ");
        cadena2 = sc.nextLine().toLowerCase();
        
        boolean cadenasIguales = true;
        /*
        if(cadena1.length() != cadena2.length()){
            cadenasIguales = false;
        }
        else{
            for(int i = 0; i < cadena1.length() && cadenasIguales; i++){
                if(cadena1.charAt(i) != cadena2.charAt(i))
                    cadenasIguales = false;
            }
        }
        */
        
        cadenasIguales = cadena1.equalsIgnoreCase(cadena2);//Devuelve true si son iguales
        
        if(cadenasIguales)
            System.out.print("Los textos son iguales");
        else{
            System.out.println("Los textos no son iguales");
            String cadena3 = (cadena1 + cadena2).toUpperCase();
            System.out.print(cadena3);
        }
        
        
    }
}
