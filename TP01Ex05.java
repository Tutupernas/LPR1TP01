/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 5: Calcular e exibir o volume de uma esfera a partir do valor de seu diâmetro que será digitado.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double diametro, raio, volume;

        System.out.print("Digite o diametro da esfera: ");
        diametro = sc.nextDouble();

        raio = diametro / 2;
        // Formula: (4/3) * PI * r^3
        volume = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);

        System.out.println("O volume da esfera e: " + volume);
    }
}
