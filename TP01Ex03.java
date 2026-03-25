/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 3: Calcular e exibir a área de um quadrado a partir do valor de sua diagonal que será digitado.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double diagonal, area;

        System.out.print("Digite o valor da diagonal do quadrado: ");
        diagonal = sc.nextDouble();

        // Area = (diagonal^2) / 2
        area = (diagonal * diagonal) / 2;

        System.out.println("A area do quadrado baseada na diagonal e: " + area);
    }
}
