/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.punto2;

/**
 *
 * @author Smith
 */
public class Punto2 {
    public static void main(String[] args) {
        int Radio = 4;
        double Pi = 3.1416;
        
        double Area = (double) Pi * (Radio * Radio);
        double Perimetro = (double) 2 * Pi * Radio;
        
        System.out.println("El área es: " + Area);
        System.out.println("El perimetro es: " + Perimetro);
    }
}

