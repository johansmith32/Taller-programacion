/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto3;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto3 {

    public static void main(String[] args) {
        int positivo = 0;
        int negativo = 0;
        Scanner scanner = new Scanner(System.in);
        int tamaño = scanner.nextInt();
        int[] numeros = new int[tamaño];
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese el número " + (i+1) + ":");
            numeros[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < 5; i++) {
            if (numeros[i] > 0) {
                positivo += 1;
            } else
            if (numeros[i] < 0) {
                negativo += 1;
            }
        }
        
        System.out.println("La cantidad de números positivos es: " + positivo);
        System.out.println("La cantidad de números negativos es: " + negativo);
    }
    
}

