/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto2;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el número " + (i+1) + ":");
            numeros[i] = scanner.nextInt();
        }
        
        int mayor = 0;
        
        for (int i = 0; i < 10; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        
        int menor = 0;
        
        for (int i = 0; i < 10; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        
        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);
    }
    
}

