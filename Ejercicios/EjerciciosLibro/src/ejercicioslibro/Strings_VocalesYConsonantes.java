/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Pide al usuario una palabra y cuenta cuantas vocales y consonantes tiene
package ejercicioslibro;

import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class Strings_VocalesYConsonantes {
    public static void main(String[] args){
        String palabra;
        Scanner sc = new Scanner(System.in);
        int vocales = 0;
        int consonantes = 0;
        
        System.out.print("Escribe una palabra: ");
        palabra = sc.next().toLowerCase();
        
        for(int i = 0; i < palabra.length(); i++){
            char c = palabra.charAt(i);
            if (c >= 'a' && c <= 'z')
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                vocales ++;
            }
            else
                consonantes ++;
        }
        
        System.out.print("La palabra tiene " + vocales + " vocales y " + consonantes + " consonantes.");
    }
}
