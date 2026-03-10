/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
import java.util.ArrayList;
import java.util.List;

public class Loja {
    
    private String nome;
    private List<MetodoPagamento> metodosDisponiveis;
    
    public Loja(String nome) {
        this.nome = nome;
        this.metodosDisponiveis = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<MetodoPagamento> getMetodosDisponiveis() {
        return metodosDisponiveis;
    }

    public void setMetodosDisponiveis(List<MetodoPagamento> metodosDisponiveis) {
        this.metodosDisponiveis = metodosDisponiveis;
    }
    
    public void adicionarMetodoPagamento(MetodoPagamento metodo) {
        metodosDisponiveis.add(metodo);
        System.out.println("Loja agora aceita: " + metodo.getNome());
    }
    
    public void finalizarCompra(MetodoPagamento metodo, double valor) {
        System.out.println("\n=== " + nome + " ===");
        System.out.println("Finalizando compra de R$ " + valor);
        metodo.processar(valor);
        System.out.println("Compra concluida com sucesso!\n");
    }
    
    public void listarMetodosPagamento() {
        System.out.println("\n--- " + nome + " - Formas de Pagamento ---");
        for (MetodoPagamento metodo : metodosDisponiveis) {
            System.out.println("   • " + metodo.getNome());
        }
        System.out.println();
    }
}