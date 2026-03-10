/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fretetest;

/**
 *
 * @author Anna
 */
public class FreteTest {

    public static void main(String[] args) {
       
        CalculadoraFrete calc = new CalculadoraFrete();
        double peso = 10.0; 
        
        System.out.println("Frete Sul: R$ " + calc.calcularFrete(new FreteSul(), peso));
        System.out.println("Frete Sudeste: R$ " + calc.calcularFrete(new FreteSudeste(), peso));
        System.out.println("Frete Nordeste: R$ " + calc.calcularFrete(new FreteNordeste(), peso));
        System.out.println("Frete Norte: R$ " + calc.calcularFrete(new FreteNorte(), peso));
        System.out.println("Frete Centro-Oeste: R$ " + calc.calcularFrete(new FreteCentroOeste(), peso));
    }
}