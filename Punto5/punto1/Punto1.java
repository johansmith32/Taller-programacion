/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto1;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sumaTotal = 0;
        int[] numeros = new int[5];
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese el número " + (i+1) + ":");
            numeros[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < 5; i++) {
            sumaTotal += numeros[i];
        }
        
        System.out.println("La suma total es: " + sumaTotal);
    }
    
}

