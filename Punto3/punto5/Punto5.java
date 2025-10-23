/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto5;

/**
 *
 * @author Smith
 */
public class Punto5 {

    public static void main(String[] args) {
        double Nota1 = 3.8;
        double Nota2 = 2.5;
        double Nota3 = 4;
        
        double Promedio = (double) (Nota1 + Nota2 + Nota3) / 3;
        
        if (Promedio < 3) {
            System.out.println("Promedio Insuficiente");
        } else
        if (Promedio < 4) {
            System.out.println("Promedio Bueno");
        } else
        if (Promedio <=5) {
            System.out.println("Promedio Excelente");
        }
    }
    
}

