/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class ManipuladorPassaros {
    
    public void fazerPassaroSeMover(Passaro passaro) {
        passaro.mover(); 
    }
    
    public void fazerPassaroVoar(PassaroVoador passaroVoador) {
        passaroVoador.voar();
    }
    
    public void fazerPassaroNadar(PassaroNadador passaroNadador) {
        passaroNadador.nadar();
    }
    
}