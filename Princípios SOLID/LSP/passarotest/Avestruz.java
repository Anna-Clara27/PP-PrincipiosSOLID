/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class Avestruz extends Passaro {
    
      @Override
    public void mover() {
        correr(); 
    }
    
    public void correr() {
        System.out.println("Avestruz correndo rapido...");
    }
}