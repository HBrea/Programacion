/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

/**
 *
 * @author Alumno
 */
public class Strings_ejemplo2 {
    public static void main(String[] args){
        String original = "Java";
        String invertida = "";
        
        for(int i = original.length() -1; i >= 0; i--){
            invertida = invertida + original.charAt(i);
        }
        
        System.out.print(invertida);
    }
}
