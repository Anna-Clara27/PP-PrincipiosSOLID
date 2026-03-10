/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
public class PagamentoTest {

    public static void main(String[] args) {
        
        System.out.println("========== SISTEMA DE COMPRAS ==========\n");
        
        Loja lojaBairro = ConfiguradorLoja.configurarLojaPadrao();
        
        Cliente anna = new Cliente("anna", 5000.00);
       
        lojaBairro.listarMetodosPagamento();
        
        System.out.println("--- COMPRAS DA ANNA ---");
        anna.comprar(lojaBairro, new PagamentoPix("anna.pereira@email.com"), 150.00);
        anna.comprar(lojaBairro, new PagamentoCartaoCredito("1234-5678", "Anna", "12/25", "123"), 80.00);
        anna.comprar(lojaBairro, new PagamentoBoleto("123.456.789-00", "Anna Pereira"), 1000.00);
        
    }
}