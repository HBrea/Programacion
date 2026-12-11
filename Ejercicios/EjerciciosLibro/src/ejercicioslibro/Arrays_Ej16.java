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
public class Arrays_Ej16 {
    public static void main(String[] args){
        int[] notasEvaluacion1 = {7,8,6,9,5};
        int[] notasEvaluacion2 = {7,8,4,9,5};
        int[] notasEvaluacion3 = {5,9,6,8,7};
        
        System.out.print("Las notas son iguales: " + Arrays.equals(notasEvaluacion1, notasEvaluacion3));
    }
    
    static boolean compararArrays(int[] t1, int[] t2){
        boolean iguales = true;
        for(byte i = 0; i < t1.length; i++){
            if(t1[i] != t2[i]){
                iguales = false;
            }
        }
        return iguales;
    }
}
