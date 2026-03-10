/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class Cliente {
    
    private String nome;
    private double saldo;
    
    public Cliente(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public void comprar(Loja loja, MetodoPagamento metodo, double valor) {
        System.out.println( nome + " quer comprar na " + loja.getNome());
        
        if (saldo >= valor) {
            loja.finalizarCompra(metodo, valor);
            saldo -= valor;
            System.out.println("Saldo restante: R$ " + saldo + "\n");
        } else {
            System.out.println("Saldo insuficiente! Necessário: R$ " + valor + ", Disponível: R$ " + saldo + "\n");
        }
    }
}