/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoPix implements MetodoPagamento{
    
    private String chavePix;
    
    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }
    
    
    @Override
    public void processar(double valor) {
        System.out.println("PIX");
        System.out.println("Chave: " + chavePix);
        System.out.println("Valor: R$ " + valor);
        System.out.println("QR Code gerado!");
        System.out.println("Pagamento confirmado!\n");
    }
    
    @Override
    public String getNome() {
        return "PIX";
    }
}