/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.pagamentotest;

/**
 *
 * @author Anna
 */
//INTERFACE - A abstração do pagamento

public interface MetodoPagamento {
    
    void processar(double valor);
    String getNome();
}