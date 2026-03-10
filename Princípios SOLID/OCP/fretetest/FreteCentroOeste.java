/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fretetest;

/**
 *
 * @author Anna
 */
//Responsabilidade: Calcular o frete apenas da região Centro-Oeste

public class FreteCentroOeste implements Frete{
    
     @Override
    public double calcular(double peso) {
        return peso * 1.1; 
    }
}