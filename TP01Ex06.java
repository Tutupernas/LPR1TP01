/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 6: Calcular e exibir a média aritmética de quatro valores quaisquer que serão digitados.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v1, v2, v3, v4, media;

        System.out.print("Digite o primeiro valor: ");
        v1 = sc.nextDouble();
        System.out.print("Digite o segundo valor: ");
        v2 = sc.nextDouble();
        System.out.print("Digite o terceiro valor: ");
        v3 = sc.nextDouble();
        System.out.print("Digite o quarto valor: ");
        v4 = sc.nextDouble();

        media = (v1 + v2 + v3 + v4) / 4;

        System.out.println("A media aritmetica e: " + media);
    }
}
