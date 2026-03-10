/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurantetest;

/**
 *
 * @author Anna
 */
// Responsabilidade única: Preparar os alimentos

public class Cozinha {
    
      public void prepararPedido(Pedido pedido) {
        
        System.out.println("\n=== COZINHA PREPARANDO PEDIDO ===");
        System.out.println("Preparando: " + pedido.getItem());
        System.out.println("Quantidade: " + pedido.getQuantidade() + " porcoes");
        System.out.println("Verificando ingredientes...");
        System.out.println("Temperando...");
        System.out.println("Cozinhando no ponto certo...");
        System.out.println("Empratando com capricho...");
        System.out.println("Pedido pronto!");
    }
    
    public void verificarEstoque(String item) {
  
        System.out.println("Verificando estoque de " + item + "...");
    }
}