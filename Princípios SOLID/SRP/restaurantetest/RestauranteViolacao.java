/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurantetest;

/**
 *
 * @author Anna
 */
// VIOLAÇÃO: Esta classe possui muitas responsabilidades (faz tudo)

public class RestauranteViolacao {
    
    private int numeroMesa;
    private String cliente;
    private String item;
    private int quantidade;
    private double precoUnitario;
    
    public RestauranteViolacao(int numeroMesa, String cliente, String item, int quantidade, double precoUnitario) {
        this.numeroMesa = numeroMesa;
        this.cliente = cliente;
        this.item = item;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
    
    
    public double calcularTotal() {
        return quantidade * precoUnitario;
    }
     
    public void prepararNaCozinha() {
        System.out.println("=== PREPARANDO PEDIDO ===");
        System.out.println("Item: " + item);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preparando ingredientes...");
        System.out.println("Cozinhando...");
        System.out.println("Finalizando prato...");
        System.out.println("Pedido pronto para servir!");
    }
    
     public void entregarNaMesa() {
        System.out.println("\n=== ENTREGANDO PEDIDO ===");
        System.out.println("Levar pedido para mesa " + numeroMesa);
        System.out.println("Cliente: " + cliente);
        System.out.println("Item: " + item + " - " + quantidade + "x");
        System.out.println("Bom apetite!");
    }
    
    public void gerarConta() {
        System.out.println("\n=== CONTA DO CLIENTE ===");
        System.out.println("Cliente: " + cliente);
        System.out.println("Mesa: " + numeroMesa);
        System.out.println("Item: " + item);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitario: R$ " + precoUnitario);
        System.out.println("Total: R$ " + calcularTotal());
        System.out.println("Formas de pagamento: Dinheiro, Cartao ou Pix");
        System.out.println("Obrigado pela preferencia!");
    }
}