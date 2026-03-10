/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.restaurantetest;

/**
 *
 * @author Anna
 */
public class RestauranteTest {

    public static void main(String[] args) {
      
        System.out.println("BEM-VINDO AO RESTAURANTE SABOR PERFEITO️\n");
        
        Pedido pedido = new Pedido(7, "Anna Almdeida", "File a Parmegiana", 2, 45.90);
        
        Cozinha cozinha = new Cozinha();
        Atendimento atendimento = new Atendimento();
       
        atendimento.receberPedido(pedido);
        
        cozinha.prepararPedido(pedido);
        
        atendimento.entregarPedido(pedido);
        
        atendimento.gerarConta(pedido);
        
        System.out.println("\n FIM DO ATENDIMENTO - CLIENTE SATISFEITO!");
    }
}