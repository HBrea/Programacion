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
public class Arrays_Ej7V3 {
    public static void main(String[] args){
        int[] numeros = new int[15];
        
        for(byte i = 0; i < numeros.length; i++){
            numeros[i] = (int) (Math.random()*100)+1;
        }
        
        
        System.out.println("Maximo: " + minMax(numeros)[1]);
        System.out.println("Minimo: " + minMax(numeros)[0]);
        
        
    }
    
    /**
     * 
     * @param t
     * @return 
     */
    static int[] minMax(int[] t){
        int[] minMax = new int[2];
        
        Arrays.sort(t);
        minMax[0] = t[0];
        minMax[1] = t[t.length-1];
        
        return minMax;
    }
}
