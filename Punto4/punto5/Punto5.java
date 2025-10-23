/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.punto5;
import java.util.Scanner;
/**
 *
 * @author Smith
 */
public class Punto5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int suma = 0;
        int cantidadNotas = 2;
        int i = 1;

        while (i <= cantidadNotas) {
            double nota = scanner.nextDouble();
            
            suma += nota;
            i += 1;
        }
        
        double promedio = (double) suma / cantidadNotas;
        System.out.println("El promedio de las notas es: " + promedio);
    }
    
}

