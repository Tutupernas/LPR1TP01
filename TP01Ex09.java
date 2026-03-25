/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 9: Calcular e exibir a tensão de um determinado circuito eletrônico a partir dos 
 * valores da resistência e corrente elétrica que serão digitados. Utilize a lei de Ohm.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double resistencia, corrente, tensao;

        System.out.print("Digite o valor da resistencia (Ohms): ");
        resistencia = sc.nextDouble();

        System.out.print("Digite o valor da corrente (Amperes): ");
        corrente = sc.nextDouble();

        // V = R * I
        tensao = resistencia * corrente;

        System.out.println("A tensao do circuito e: " + tensao + " Volts.");
    }
}
