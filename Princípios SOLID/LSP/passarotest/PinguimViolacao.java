/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class PinguimViolacao extends PassaroViolacao{
    
    @Override
    public void voar() {
       
        throw new UnsupportedOperationException("Pinguim nao voa!");
    }
 
    public void nadar() {
        System.out.println("Pinguim nadando...");
    }
}