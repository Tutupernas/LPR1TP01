/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 10: Entrar via teclado com o valor de uma temperatura em graus Celsius, 
 * calcular e exibir sua temperatura equivalente em Fahrenheit.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius, fahr;

        System.out.print("Digite a temperatura em Celsius: ");
        celsius = sc.nextDouble();

        // Formula: F = C * 1.8 + 32
        fahr = (celsius * 1.8) + 32;

        System.out.println("A temperatura em Fahrenheit e: " + fahr);
    }
}
