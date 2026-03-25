/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 17: Entrar com X e Y. Calcular X elevado a Y usando funções Exp e Ln.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x, y, resultado;

        System.out.print("Digite o valor de X (base): ");
        x = sc.nextDouble();
        System.out.print("Digite o valor de Y (expoente): ");
        y = sc.nextDouble();

        // Usando a propriedade: x^y = e^(y * ln(x))
        resultado = Math.exp(y * Math.log(x));

        System.out.println(x + " elevado a " + y + " e: " + resultado);
    }
}
