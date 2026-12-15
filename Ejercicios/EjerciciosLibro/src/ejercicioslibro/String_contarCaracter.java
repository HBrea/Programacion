/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Que lea una cadena de texto y un caracter por teclado y cuente cuantas veces aparece el caracter en la cadena
package ejercicioslibro;

import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class String_contarCaracter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String texto;
        char caracter;
        
        System.out.print("Escribe un texto: ");
        texto = sc.nextLine();
        System.out.print("Escribe un caracter: ");
        caracter = sc.next().charAt(0);
        
    }
}
