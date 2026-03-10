/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoBoleto implements MetodoPagamento{
    
    private String cpf;
    private String nome;
    
    public PagamentoBoleto(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    @Override
    public void processar(double valor) {
        System.out.println("BOLETO BANCARIO");
        System.out.println("Sacado: " + nome);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Codigo de barras: 12345.67890...");
        System.out.println("Boleto gerado!\n");
    }
    
    @Override
    public String getNome() {
        return "Boleto Bancario";
    }
}