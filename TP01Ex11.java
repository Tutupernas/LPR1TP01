/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 11: A partir do diâmetro de um círculo que será digitado, calcular e exibir sua área.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double diametro, raio, area;

        System.out.print("Digite o diametro do circulo: ");
        diametro = sc.nextDouble();

        raio = diametro / 2;
        area = Math.PI * Math.pow(raio, 2);

        System.out.println("A area do circulo e: " + area);
    }
}
