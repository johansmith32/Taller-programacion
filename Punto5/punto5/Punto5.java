/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto5;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto5 {

    public static void main(String[] args) {
        int aprobada = 0;
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int[] notas = new int[N];
        
        for (int i = 0; i < N; i++) {
            System.out.println("Ingrese la nota " + (i+1) + ":");
            notas[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < N; i++) {
            if (notas[i] >= 3) {
                aprobada += 1;
            }
        }
        
        System.out.println("La cantidad de notas aprobadas son:  " + aprobada);
    }
    
}

