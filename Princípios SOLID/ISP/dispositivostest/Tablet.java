/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dispositivostest;

/**
 *
 * @author Anna
 */

public class Tablet implements Dispositivo, ReprodutorVideo, Navegador{
    
     @Override
    public void ligar() {
        System.out.println("Tablet ligado");
    }
    
    @Override
    public void desligar() {
        System.out.println("Tablet desligado");
    }
    
    @Override
    public void reproduzirVideo() {
        System.out.println("Reproduzindo video no tablet");
    }
    
    @Override
    public void navegarNaInternet() {
        System.out.println("Tablet navegando na internet");
    }
}