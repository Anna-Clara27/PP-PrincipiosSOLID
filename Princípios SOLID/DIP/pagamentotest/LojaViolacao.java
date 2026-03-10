/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
//Classe de alto nível - depende diretamente de classe concreta
public class LojaViolacao {
    
    //PROBLEMA/VIOLAÇÃO: Dependência direta de classes concretas!
    private PagamentoCartaoCredViolacao pagamentoCartao;
    private PagamentoBoletoViolacao pagamentoBoleto;
    private PagamentoPixViolacao pagamentoPIX;
    
    //A loja precisa conhecer TODAS as formas de pagamento
    public LojaViolacao() {
        // Cria as dependências diretamente
        this.pagamentoCartao = new PagamentoCartaoCredViolacao("1234-5678", "Anna Pereira", "12/25", "123");
        this.pagamentoBoleto = new PagamentoBoletoViolacao("123.456.789-00", "Anna Pereira");
        this.pagamentoPIX = new PagamentoPixViolacao("anna.pereira@email.com");
    }

    public PagamentoCartaoCredViolacao getPagamentoCartao() {
        return pagamentoCartao;
    }

    public void setPagamentoCartao(PagamentoCartaoCredViolacao pagamentoCartao) {
        this.pagamentoCartao = pagamentoCartao;
    }

    public PagamentoBoletoViolacao getPagamentoBoleto() {
        return pagamentoBoleto;
    }

    public void setPagamentoBoleto(PagamentoBoletoViolacao pagamentoBoleto) {
        this.pagamentoBoleto = pagamentoBoleto;
    }

    public PagamentoPixViolacao getPagamentoPIX() {
        return pagamentoPIX;
    }

    public void setPagamentoPIX(PagamentoPixViolacao pagamentoPIX) {
        this.pagamentoPIX = pagamentoPIX;
    }
    
    public void finalizarCompra(String tipoPagamento, double valor) {
        System.out.println("=== FINALIZANDO COMPRA NA LOJA ===\n");
        
        if (tipoPagamento.equals("CARTAO")) {
            pagamentoCartao.processarPagamento(valor);
            pagamentoCartao.gerarComprovante();
        } 
        else if (tipoPagamento.equals("BOLETO")) {
            pagamentoBoleto.gerarBoleto(valor);
            pagamentoBoleto.registrarBoleto();
        } 
        else if (tipoPagamento.equals("PIX")) {
            pagamentoPIX.gerarQRCode(valor);
            pagamentoPIX.verificarPagamento();
        } 
        else {
            System.out.println("Forma de pagamento invalida!");
        }
        
        System.out.println("Compra finalizada!\n");
    }
}