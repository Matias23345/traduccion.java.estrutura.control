/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tareajava;

/**
 * @author Matias Roberto Moncada Astudillo
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contrasena;
        do {
            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();
        } while (!contrasena.equals("java2026"));
        System.out.println("Acceso concedido");
    }
}

