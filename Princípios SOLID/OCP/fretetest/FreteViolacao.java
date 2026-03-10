/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fretetest;

/**
 *
 * @author Anna
 */
public class FreteViolacao {
    
     public double calcularFrete(String regiao, double peso) {
        if (regiao.equals("SUL")) {
            return peso * 0.5; 
        }
        else if (regiao.equals("SUDESTE")) {
            return peso * 0.8;
        }
        else if (regiao.equals("NORDESTE")) {
            return peso * 1.2; 
        }
        else if (regiao.equals("NORTE")) {
            return peso * 1.5; 
        }
        else if (regiao.equals("CENTRO-OESTE")) {
            return peso * 1.1; 
        }
       
        return 0;
    }
}