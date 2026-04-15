/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.batalhanaval;

import static com.mycompany.batalhanaval.jogo.e;

/**
 *
 * @author felip
 */
public class tabuleiro {
   String[][] matriz = {
            {"0", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J"},
            {"1", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"2", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"3", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"4", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"5", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"6", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"7", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"8", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"9", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
            {"10","-", "-", "-", "-", "-", "-", "-", "-", "-", "-"}
        };
   private String nome;
   private int vida;
    
    public tabuleiro(){
        
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
    
    
      public void mostraMatriz( ){
           for (int i = 0; i < this.matriz.length; i++) {
               for (int j = 0; j < this.matriz.length; j++) {
                   System.out.print( " " + this.matriz[i][j]);
                   
               }System.out.println();
               
           }
       }
       
   public boolean IsOcupado(int x, int y){
       boolean sim ;
       if (this.matriz[x][y] == "1" ) {
           return true;
       }
       else {
           return false;
       }
       
   }
     
     
}
