/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dispositivostest;

/**
 *
 * @author Anna
 */
public class CameraDigitalViolacao implements DispositivoEletronicoViolacao {
    
     @Override
    public void ligar() {
        System.out.println("Camera digital ligada");
    }
    
    @Override
    public void desligar() {
        System.out.println("Camera digital desligada");
    }
    
    @Override
    public void reproduzirVideo() {
        System.out.println("Reproduzindo video na camera digital");
    }
    
    @Override
    public void tirarFoto() {
        System.out.println("Tirando foto na camera digital");
    }
    
    @Override
    public void fazerLigacao() {
        throw new UnsupportedOperationException("Camera digital nao faz ligacao!");
    }
    
    @Override
    public void navegarNaInternet() {
        throw new UnsupportedOperationException("Camera digital nao tem internet!");
    }
}