/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioslibro;

/**
 *
 * @author Alumno
 */
public class Arrays_FuncionBusqueda {
    
    /**
     * 
     * @param t direccion del array
     * @param valor valor a encontrar dentro del array
     * @return true si encuentra el valor, false si no lo encuentra en el array.
     */
    static boolean busquedaValor(int[] t,int valor){
        boolean valorExiste = false;
        for(int i = 0; i < t.length && !valorExiste; i++){
            if(t[i] == valor)
                valorExiste = true;
        }
        
        return valorExiste;
        
    }
    
    /**
     * 
     * @param t direccion del array
     * @param valor valor a encontrar dentro del array
     * @return posicion del valor dentro del array, -1 si no lo encuentra
     */
    static int posicionValor(int[] t,int valor){
        int posicionValor = -1;
        for(int i = 0; i < t.length && posicionValor == -1; i++){
            
            if(t[i] == valor)
                posicionValor = i;
            
        }
        return posicionValor;
    }
}
