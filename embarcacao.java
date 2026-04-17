/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.batalhanaval;

/**
 *
 * @author felip
 */
public class embarcacao {
    
    static char[] abc = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'}; // usado para ver a letra e pega a posicao + 1 para pegar o valor ex a = 1 
  
    
    int tamanho;

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public embarcacao(int tamanho) {
        this.tamanho = tamanho;
    }
 
    
    public embarcacao(){}
    
}
