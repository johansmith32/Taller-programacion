/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto3;

/**
 *
 * @author Smith
 */
public class Punto3 {

    public static void main(String[] args) {
        int Compra = 90000;
        
        if (Compra >= 100000) {
            int TotalAPagar = (int) (Compra * 0.9);
            System.out.println("El total a pagar es: " + TotalAPagar);
        } else {
            int TotalAPagar = (int) Compra;
            System.out.println("El total a pagar es: " + TotalAPagar);
        }
    }
    
}

