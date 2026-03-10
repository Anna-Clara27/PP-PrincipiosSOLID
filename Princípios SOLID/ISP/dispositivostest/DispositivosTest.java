/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dispositivostest;

/**
 *
 * @author Anna
 */
public class DispositivosTest {

    public static void main(String[] args) {
       
        System.out.println("=== LOJA DE ELETRONICOS ===\n");
        
        Smartphone2 iphone = new Smartphone2();
        CameraDigital canon = new CameraDigital();
        Tablet ipad = new Tablet();
        
        // TESTE 1: Cada um faz apenas o que pode
        System.out.println("--- TESTANDO CAMERA ---");
        testarDispositivoBasico(canon);
        testarCamera(canon);
        
        
        System.out.println("\n--- TESTANDO TABLET ---");
        testarDispositivoBasico(ipad);
        testarNavegador(ipad);
        testarReprodutorVideo(ipad);
        
        System.out.println("\n--- TESTANDO SMARTPHONE ---");
        testarDispositivoBasico(iphone);
        testarCamera(iphone);
        testarTelefone(iphone);
        testarNavegador(iphone);
        testarReprodutorVideo(iphone);
        
    }
    
    // Métodos específicos para cada capacidade
    public static void testarDispositivoBasico(Dispositivo d) {
        d.ligar();
        d.desligar();
    }
    
    public static void testarCamera(Camera c) {
        c.tirarFoto();
    }
    
    public static void testarTelefone(Telefone t) {
        t.fazerLigacao();
    }
    
    public static void testarNavegador(Navegador n) {
        n.navegarNaInternet();
    }
    
    public static void testarReprodutorVideo(ReprodutorVideo r) {
        r.reproduzirVideo();
    }
}