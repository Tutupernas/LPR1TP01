/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 12: Calcular e exibir o volume de um cone a partir dos valores da altura 
 * e do raio da base que serão digitados.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double altura, raio, volume;

        System.out.print("Digite a altura do cone: ");
        altura = sc.nextDouble();

        System.out.print("Digite o raio da base: ");
        raio = sc.nextDouble();

        // V = (1/3) * PI * r^2 * h
        volume = (1.0 / 3.0) * Math.PI * Math.pow(raio, 2) * altura;

        System.out.println("O volume do cone e: " + volume);
    }
}
