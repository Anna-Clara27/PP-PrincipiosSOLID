/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class Canarinho extends Passaro implements PassaroVoador{
    
     @Override
    public void mover() {
        voar(); 
    }
    
    @Override
    public void voar() {
        System.out.println("Canarinho voando rapido...");
    }
}