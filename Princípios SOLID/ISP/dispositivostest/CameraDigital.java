/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dispositivostest;

/**
 *
 * @author Anna
 */
public class CameraDigital implements Dispositivo, Camera, ReprodutorVideo {
    
     @Override
    public void ligar() {
        System.out.println("Camera digital ligada");
    }
    
    @Override
    public void desligar() {
        System.out.println("Camera digital desligada");
    }
    
    @Override
    public void tirarFoto() {
        System.out.println("Foto tirada com camera digital");
    }
    
    @Override
    public void reproduzirVideo() {
        System.out.println("Reproduzindo video na camera digital");
    }
}