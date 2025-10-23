/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.company.punto4;

/**
 *
 * @author Smith
 */
public class Punto4 {

    public static void main(String[] args) {
        int par = 0;
        int n = 1;

        while (n <= 50) {
            if (n % 2 == 0) {
                par += 1;
            }
            
            n +=1;
        }
        System.out.println("La cantidad de números pares es: " + par);
    }
    
}

