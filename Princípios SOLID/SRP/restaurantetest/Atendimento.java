/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurantetest;

/**
 *
 * @author Anna
 */
 // Responsabilidade única: Atender o cliente na mesa

public class Atendimento {
    
    public void receberPedido(Pedido pedido) {
      
        System.out.println("\n=== GARCOM ANOTANDO PEDIDO ===");
        System.out.println("Mesa " + pedido.getNumeroMesa() + " - Pedido: " + pedido.getItem());
    }
    
     public void entregarPedido(Pedido pedido) {
    
        System.out.println("\n=== GARCOM ENTREGANDO PEDIDO ===");
        System.out.println("Para a mesa " + pedido.getNumeroMesa());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Prato: " + pedido.getItem());
        System.out.println("Bom apetite!");
    }
    
    public void gerarConta(Pedido pedido) {
        
        System.out.println("\n=== RESTAURANTE SABOR PERFEITO ===");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Mesa: " + pedido.getNumeroMesa());
        System.out.println("----------------------------------------");
        System.out.println("Item: " + pedido.getItem());
        System.out.println("Quantidade: " + pedido.getQuantidade() + "x");
        System.out.printf("Preco unitario: R$ %.2f%n", pedido.getPrecoUnitario());
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL A PAGAR: R$ %.2f%n", pedido.calcularTotal());
        System.out.println("Obrigado pela preferencia!");
    }    
}