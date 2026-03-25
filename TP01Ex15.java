/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 15: Entrar com a cotação do dólar e uma quantidade de dólares. Calcular valor em Reais.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cotacao, dolares, reais;

        System.out.print("Digite a cotacao do dolar: ");
        cotacao = sc.nextDouble();

        System.out.print("Digite a quantidade de dolares: ");
        dolares = sc.nextDouble();

        reais = dolares * cotacao;

        System.out.println("O valor em Reais e: R$ " + reais);
    }
}
