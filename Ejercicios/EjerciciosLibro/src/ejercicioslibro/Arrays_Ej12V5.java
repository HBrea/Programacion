/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Arrays_Ej12V5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] combinacionGanadora = new int[6];
        int[] apuesta = new int[6];
        
        System.out.println("Escribe la combinacion ganadora: ");
        pedirCombinacion(combinacionGanadora);
        
        
        System.out.println("Escribe la apuesta: ");
        pedirCombinacion(apuesta);
        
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
    
    /**
     * 
     * @param t 
     */
    static void pedirCombinacion(int[] t){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < t.length; i++){
            do{
                try{
                System.out.print((i+1) + "º numero: ");
                t[i] = sc.nextInt();
                }catch(InputMismatchException e){
                System.out.println("Debes introducir un numero entero");
                sc.nextLine();
                }
                if(t[i] < 1 || t[i] > 49)
                    System.out.println("Solo puedes introducir numeros del 1 al 49");
                
                //Comprueba que no se repita el numero
                
            }while(!(t[i] > 0) || !(t[i] < 50));
        }
    }
}
