/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.punto4;

/**
 *
 * @author Smith
 */
public class Punto4 {

    public static void main(String[] args) {
        int Numero1 = 1;
        int Numero2 = 2;
        int Numero3 = 3;
        
        if (Numero1>Numero2 && Numero1>Numero3) {
            System.out.println("El número mayor es el primero y es: " + Numero1);
        } else
        if (Numero2>Numero1 && Numero2>Numero3) {
            System.out.println("El número mayor es el segundo y es: " + Numero2);
        } else
        if (Numero3>Numero2 && Numero3>Numero1) {
            System.out.println("El número mayor es el tercero y es: " + Numero3);
        }
    }
    
}

