/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;

/*
 * Exercício 13: Calcular e exibir a velocidade final (em km/h) de um automóvel, a partir dos 
 * valores da velocidade inicial (em m/s), da aceleração (m/s2) e do tempo (s).
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v0, a, t, vFinalMS, vFinalKMH;

        System.out.print("Velocidade inicial (m/s): ");
        v0 = sc.nextDouble();
        System.out.print("Aceleracao (m/s2): ");
        a = sc.nextDouble();
        System.out.print("Tempo (s): ");
        t = sc.nextDouble();

        // v = v0 + a*t
        vFinalMS = v0 + (a * t);
        
        // Converter m/s para km/h (multiplica por 3.6)
        vFinalKMH = vFinalMS * 3.6;

        System.out.println("A velocidade final e: " + vFinalKMH + " km/h");
    }
}
