/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 7: Calcular e exibir a média geométrica de dois valores quaisquer que serão digitados.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v1, v2, mediaGeo;

        System.out.print("Digite o primeiro valor: ");
        v1 = sc.nextDouble();
        System.out.print("Digite o segundo valor: ");
        v2 = sc.nextDouble();

        mediaGeo = Math.sqrt(v1 * v2);

        System.out.println("A media geometrica e: " + mediaGeo);
    }
}