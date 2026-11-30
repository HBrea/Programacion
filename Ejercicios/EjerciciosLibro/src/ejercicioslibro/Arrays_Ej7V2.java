/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

import java.util.Arrays;
/**
 *
 * @author Alumno
 */
public class Arrays_Ej7V2 {
    public static void main(String[] args){
        int[] numeros = new int[15];
        
        for(byte i = 0; i < numeros.length; i++){
            numeros[i] = (int) (Math.random()*100)+1;
        }
        
        
        System.out.println("Maximo: " + maximo(numeros));
        System.out.println("Minimo: " + minimo(numeros));
        
        
    }
    
    static int maximo(int[] t){
        Arrays.sort(t);
        return t[t.length-1];
    }
    
    static int minimo(int[] t){
        Arrays.sort(t);
        return t[0];
    }
}
