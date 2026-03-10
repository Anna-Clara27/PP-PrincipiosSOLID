/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoCartaoCredito implements MetodoPagamento{
    
    private String numeroCartao;
    private String nomeTitular;
    private String validade;
    private String cvv;
    
    public PagamentoCartaoCredito(String numeroCartao, String nomeTitular, 
                                   String validade, String cvv) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.validade = validade;
        this.cvv = cvv;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
    
    
    @Override
    public void processar(double valor) {
        System.out.println("CARTAO DE CREDITO");
        System.out.println("Cartao: " + numeroCartao);
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Transacao aprovada!\n");
    }
    
    @Override
    public String getNome() {
        return "Cartao de Credito";
    }
    
    public void gerarComprovante() {
        System.out.println("Comprovante gerado");
    }
}