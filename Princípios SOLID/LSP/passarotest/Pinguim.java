/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class Pinguim extends Passaro implements PassaroNadador{
    
     @Override
    public void mover() {
        nadar(); 
    }
    
    @Override
    public void nadar() {
        System.out.println("Pinguim nadando com estilo...");
    }
}