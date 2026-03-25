/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 4: A partir dos valores da base e altura de um triângulo, calcular e exibir sua área.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base, altura, area;

        System.out.print("Digite a base do triangulo: ");
        base = sc.nextDouble();

        System.out.print("Digite a altura do triangulo: ");
        altura = sc.nextDouble();

        area = (base * altura) / 2;

        System.out.println("A area do triangulo e: " + area);
    }
}
