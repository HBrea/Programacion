/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

/**
 *
 * @author Alumno
 */
public class Strings_Ejemplo1 {
    public static void main(String[] args){
        String frase = "Hola, que tal";
        frase = frase.toLowerCase();
        int vocales = 0;
        
        for(int i = 0; i < frase.length(); i++){
            if(frase.charAt(i) == 'a' || frase.charAt(i) == 'e' || frase.charAt(i) == 'i' || frase.charAt(i) == 'o' || frase.charAt(i) =='u'){
                vocales += 1;
            }
        }
        
        System.out.print("Vocales: " + vocales);
    }
}
