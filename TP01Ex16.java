/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 16: Entrar com ângulo em graus, exibir seno, cosseno, tangente e secante em radianos.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double graus, rad;

        System.out.print("Digite o angulo em graus: ");
        graus = sc.nextDouble();

        rad = Math.toRadians(graus);

        System.out.println("Seno: " + Math.sin(rad));
        System.out.println("Cosseno: " + Math.cos(rad));
        System.out.println("Tangente: " + Math.tan(rad));
        // Secante = 1 / Cosseno
        System.out.println("Secante: " + (1.0 / Math.cos(rad)));
    }
}
