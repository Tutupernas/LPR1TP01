/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lpr1t1;
import java.util.Scanner;
/*
 * Exercício 18: Entrar com o valor de cinco produtos e o pagamento. Calcular o troco.
 * Arthur Godoy e Felipe Barretto
 */
public class TP01Ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double p1, p2, p3, p4, p5, total, pagamento, troco;

        System.out.print("Valor do produto 1: ");
        p1 = sc.nextDouble();
        System.out.print("Valor do produto 2: ");
        p2 = sc.nextDouble();
        System.out.print("Valor do produto 3: ");
        p3 = sc.nextDouble();
        System.out.print("Valor do produto 4: ");
        p4 = sc.nextDouble();
        System.out.print("Valor do produto 5: ");
        p5 = sc.nextDouble();

        total = p1 + p2 + p3 + p4 + p5;
        System.out.println("Total da compra: R$ " + total);

        System.out.print("Valor pago: ");
        pagamento = sc.nextDouble();

        troco = pagamento - total;

        if (troco < 0) {
            System.out.println("Faltam R$ " + Math.abs(troco));
        } else {
            System.out.println("Troco a devolver: R$ " + troco);
        }
    }
}
