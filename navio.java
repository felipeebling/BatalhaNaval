/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.batalhanaval;

import static com.mycompany.batalhanaval.bote.e;

/**
 *
 * @author felip
 */
public class navio extends embarcacao {
    int tamanho = 3;

    public navio(int tamanho) {
        super(tamanho);
    }

    public navio() {
    }
    
    
    public static String [][] montaNavioMatriz(String [][]matriz){
       
            
        
        System.out.println(" 3 espacos");
        boolean ok = false;
        boolean tres = false;
        while(!ok && !tres){
            
            for (int i = 0; i < 3; i++) {
                
               System.out.println("Digite a posicao Ex A9");
           String localizacao = e.next().toUpperCase();
           int x =0;
           int y = 0;
            char x1 = localizacao.charAt(0);
            char y1 = localizacao.charAt(1);
            
                if (localizacao.endsWith("10")) {
                      y = 10;
                }else{
                     y =  Character.getNumericValue(y1);
                }
            
            
            for (int k = 0; k < abc.length; k++) {
                if (x1 == abc[k]) {
                   x = k + 1;
                    
                }
            }
            
            
            if (x > 0 && x < 11 && y > 0 && y < 11) {
                if (matriz[y][x].equals("-") ) {
                    matriz[y][x] = "1"; 
                    ok = true;
                }else{
                    System.out.println("Ja esta ocupado");
                }
            }else{
                System.out.println("X ou Y fora do range");
            }
            
            
            
            
            
                if (i == 2 ) {
                    tres = true;
                }
            }
        }
         return matriz;
        }
}
