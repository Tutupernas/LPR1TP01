/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 8: Sabendo que uma milha marítima equivale a 1852 metros e que um quilômetro possui 1000 metros, 
 * fazer um programa para converter milhas marítimas em quilômetros.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double milhas, km;

        System.out.print("Digite o valor em milhas maritimas: ");
        milhas = sc.nextDouble();

        // 1 milha = 1852m. 1852m = 1.852km
        km = milhas * 1.852;

        System.out.println(milhas + " milhas equivalem a " + km + " km.");
    }
}
