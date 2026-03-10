/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dispositivostest;

/**
 *
 * @author Anna
 */
public class Smartphone2 implements Dispositivo, Camera, ReprodutorVideo, Telefone, Navegador {
    
     @Override
    public void ligar() {
        System.out.println("Smartphone ligado");
    }
    
    @Override
    public void desligar() {
        System.out.println("Smartphone desligado");
    }
    
    @Override
    public void tirarFoto() {
        System.out.println("Foto tirada com smartphone");
    }
    
    @Override
    public void reproduzirVideo() {
        System.out.println("Reproduzindo video no smartphone");
    }
    
    @Override
    public void fazerLigacao() {
        System.out.println("Fazendo ligacao do smartphone");
    }
    
    @Override
    public void navegarNaInternet() {
        System.out.println("Navegando no smartphone");
    }
}