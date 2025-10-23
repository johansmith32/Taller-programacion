/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto4;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tamaño = scanner.nextInt();
        int[] numeros = new int[tamaño];
        int[] inverso = new int[tamaño];
        
        for (int i = 0; i < tamaño; i++) {
            System.out.println("Ingrese el número " + (i+1) + ":");
            numeros[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < tamaño; i++) {
            inverso[i] = numeros[tamaño-1-i];
        }
        
        for (int i = 0; i < tamaño; i++) {
            System.out.println(inverso[i]);
        }
    }
    
}

