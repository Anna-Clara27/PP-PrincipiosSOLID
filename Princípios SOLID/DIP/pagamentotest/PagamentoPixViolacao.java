/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoPixViolacao {
    
    private String chavePIX;
    
    public PagamentoPixViolacao(String chavePIX) {
        this.chavePIX = chavePIX;
    }

    public String getChavePIX() {
        return chavePIX;
    }

    public void setChavePIX(String chavePIX) {
        this.chavePIX = chavePIX;
    }
    
    public void gerarQRCode(double valor) {
        System.out.println("GERANDO PAGAMENTO PIX");
        System.out.println("Chave PIX: " + chavePIX);
        System.out.println("Valor: R$ " + valor);
        System.out.println("QR Code: [#########]");
        System.out.println("Codigo copia e cola: 00020126580014BR.GOV.BCB.PIX...");
        System.out.println("Aguardando pagamento...\n");
    }
    
    public void verificarPagamento() {
        System.out.println("Verificando se o PIX foi pago...");
    }
}