/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;   

/*
 * Exercício 14: Calcular e exibir o volume livre de um ambiente que contém uma esfera de raio “r” 
 * inscrita em um cubo perfeito de aresta “a”.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r, a, volCubo, volEsfera, volLivre;

        System.out.print("Digite a aresta do cubo (a): ");
        a = sc.nextDouble();
        System.out.print("Digite o raio da esfera (r): ");
        r = sc.nextDouble();

        volCubo = Math.pow(a, 3);
        volEsfera = (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
        
        volLivre = volCubo - volEsfera;

        System.out.println("O volume livre e: " + volLivre);
    }
}
