/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.batalhanaval;

import java.util.Scanner;

/**
 *
 * @author felip
 */
public class bote extends embarcacao {
    
    static Scanner e = new Scanner (System.in);
    int tamanho = 1;

    public bote(int tamanho) {
        super(tamanho);
    }

    public bote() {
    }
    
    
    
    public static String [][] montaBoteMatriz(String [][]matriz){
        System.out.println("1 espaco");
        boolean ok = false;
        
        while(!ok){
         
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
            
            
            for (int i = 0; i < abc.length; i++) {
                if (x1 == abc[i]) {
                   x = i + 1;
                    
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
        }
        
       
        
        
     return matriz;
        
    }
    
}
