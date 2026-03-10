/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
//Responsabilidade única: Configurar/inicializar lojas

public class ConfiguradorLoja {
    
    public static Loja configurarLojaPadrao() {
        Loja loja = new Loja("Loja do Bairro");
        
        loja.adicionarMetodoPagamento(new PagamentoCartaoCredito("1234-5678-9012-3456", "Anna Pereira", "12/25", "123"));
            
        loja.adicionarMetodoPagamento(new PagamentoBoleto("123.456.789-00", "Anna Pereira"));
            
        loja.adicionarMetodoPagamento(new PagamentoPix("anna.pereira@email.com"));
            
        return loja;
    }
}