/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author Alumno
 */
public class Arrays_Ej12V1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] combinacionGanadora = new int[6];
        int[] apuesta = new int[6];
        System.out.print("Escribe la combinacion ganadora: ");
        for(int i = 0; i < combinacionGanadora.length; i++){
            System.out.print((i+1) + "º numero: ");
            combinacionGanadora[i] = sc.nextInt();
        }
        
        System.out.print("Escribe la apuesta: ");
        for(int i = 0; i < apuesta.length; i++){
            System.out.print((i+1) + "º numero: ");
            apuesta[i] = sc.nextInt();
        }
        
        System.out.print("Aciertos: " + aciertosApuesta(combinacionGanadora,apuesta));
    }
    
    /**
     * 
     * @param cGanadora
     * @param apuesta
     * @return 
     */
    static byte aciertosApuesta(int[] cGanadora, int[] apuesta){
        byte aciertos = 0;
        
        Arrays.sort(apuesta);
        
        for(byte i = 0; i < cGanadora.length; i++){
            if(Arrays.binarySearch(apuesta, cGanadora[i]) > -1)
                aciertos++;
        }
        return aciertos;
    }
}
