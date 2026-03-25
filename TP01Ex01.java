package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 1: Entrar via teclado com a base e a altura de um retângulo, calcular e exibir sua área.
 * Arthur Godoy e Felipe Barretto
 */

public class TP01Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base, altura, area;

        System.out.print("Digite a base do retangulo: ");
        base = sc.nextDouble();

        System.out.print("Digite a altura do retangulo: ");
        altura = sc.nextDouble();

        area = base * altura;

        System.out.println("A area do retangulo e: " + area);
    }
}