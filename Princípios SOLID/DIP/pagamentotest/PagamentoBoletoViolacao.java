/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoBoletoViolacao {
    
    private String cpf;
    private String nome;
    
    public PagamentoBoletoViolacao(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    
    public void gerarBoleto(double valor) {
        System.out.println("GERANDO BOLETO BANCARIO");
        System.out.println("Sacado: " + nome + " (CPF: " + cpf + ")");
        System.out.println("Valor: R$ " + valor);
        System.out.println("Codigo de barras: 12345.67890 12345.67890 12345.67890 12345.67890");
        System.out.println("Vencimento: 5 dias uteis");
        System.out.println("Boleto gerado com sucesso!\n");
    }
    
    public void registrarBoleto() {
        System.out.println("Registrando boleto no banco...");
    }
}