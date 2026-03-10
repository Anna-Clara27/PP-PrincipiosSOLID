/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.passarotest;

/**
 *
 * @author Anna
 */
public class PassaroTest {

    public static void main(String[] args) {
      
        ManipuladorPassaros teste = new ManipuladorPassaros();
        
        Canarinho canarinho = new Canarinho();
        Pinguim pinguim = new Pinguim();
        Avestruz avestruz = new Avestruz();
        
        System.out.println("=== MOVENDO PASSAROS ===");
        teste.fazerPassaroSeMover(canarinho); 
        teste.fazerPassaroSeMover(pinguim);   
        teste.fazerPassaroSeMover(avestruz);  
        
        System.out.println("\n=== FAZENDO VOAR ===");
        teste.fazerPassaroVoar(canarinho); 
        // teste.fazerPassaroVoar(pinguim);    // RRO DE COMPILAÇÃO
        
        //Só quem nada pode usar este método
        System.out.println("\n=== FAZENDO NADAR ===");
        teste.fazerPassaroNadar(pinguim);     
        // teste.fazerPassaroNadar(andorinha);   // ERRO DE COMPILAÇÃO
    }
}