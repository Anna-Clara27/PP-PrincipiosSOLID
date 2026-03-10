/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurantetest;

/**
 *
 * @author Anna
 */
 // Responsabilidade única: Armazenar dados do pedido

public class Pedido {
    
    private int numeroMesa;
    private String cliente;
    private String item;
    private int quantidade;
    private double precoUnitario;
    
    public Pedido(int numeroMesa, String cliente, String item, int quantidade, double precoUnitario) {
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
}