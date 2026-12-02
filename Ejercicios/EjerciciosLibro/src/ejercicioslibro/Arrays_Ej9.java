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
public class Arrays_Ej9 {
    public static void main(String[] args){
        int[] a = {3,2,1};
        
        System.out.print(Arrays.toString(copiarArray(a, 12)));
        
    }
    
    static int[] copiarArray(int[] origen, int longitud){
        int[] copia = new int[longitud];
        
        for(int i = 0; i < copia.length; i++){
            try{
            copia[i] = origen[i];
            }catch(ArrayIndexOutOfBoundsException e){
            copia[i] = 0;
            }
        }
        
        return copia;
    }
}
