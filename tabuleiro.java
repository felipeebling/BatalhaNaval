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
public class tabuleiro {

    static Scanner e = new Scanner(System.in);
    String[][] matriz = {
        {"0 ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J"},
        {"1|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"2|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"3|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"4|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"5|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"6|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"7|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"8|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"9|", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"},
        {"10", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"}
    };
    private String nome;
    private int vida;

    public tabuleiro() {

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

    public void mostraMatriz() {
        for (int i = 0; i < this.matriz.length; i++) {
            for (int j = 0; j < this.matriz.length; j++) {

                String mapa = this.matriz[i][j];

                if (mapa.equals("2")) {
                    System.out.print(" X"); //aqui acertou
                } else if (mapa.equals("3")) { 
                    System.out.print(" O");//aqui atirou na agua
                } else {

                    System.out.print(" " + mapa);
                }

            }
            System.out.println(); 
        }
    }

    public void mostraTabuleiroInimigo() {
        System.out.println("Tabuleiro Inimigo: ");

        for (int i = 0; i < this.matriz.length; i++) {
            for (int j = 0; j < this.matriz.length; j++) { // isso aqui disfarca o mapa do defensor

                String mapa = this.matriz[i][j];

                if (mapa.equals("1")) {
                    System.out.print(" -");

                } else if (mapa.equals("2")) {
                    System.out.print(" X");

                } else if (mapa.equals("3")) {
                    System.out.print(" O");

                } else {
                    System.out.print(" " + mapa);
                }

            }
            System.out.println();

        }
    }

    public boolean recebeTiro() {

        embarcacao a = new embarcacao();
        boolean valido = false;

        while (!valido) {
            
            String local = "";
            
             while(local.length()< 2 ){ // aqui deu muito erro quando so digitava 1 char 
            System.out.println("Faca sua jogada: Ex A10");
             local = e.nextLine().toUpperCase();
            }
             
            int x = 0;
            int y = 0;
            char x1 = local.charAt(0);
            char y1 = local.charAt(1);

            if (local.endsWith("10")) {  // outro ajuste tecnico de alta precisao para pegar valor com 2 char pq so pegava 1 no y1
                y = 10;
            } else {
                y = Character.getNumericValue(y1);
            }

            for (int i = 0; i < a.abc.length; i++) { //gambiarra para pegar a letra como numero
                if (x1 == a.abc[i]) {
                    x = i + 1;

                }
            }

            if (x > 0 && x < 11 && y > 0 && y < 11) {

                if (this.matriz[y][x].equals("1")) {
                    this.matriz[y][x] = "2"; // recebeu tiro e destruiu o alvo
                    System.out.println("Na mosca!!");
                    valido = true;
                    return true; // acertou embarcacao

                }

                if (this.matriz[y][x].equals("-")) {
                    this.matriz[y][x] = "3"; // acertou na agua 
                    System.out.println();
                    System.out.println("Acertou mas foi a agua");
                    valido = true;
                    return false;
                }
                if (this.matriz[y][x].equals("2") || this.matriz[y][x].equals("3") ) { 
                    System.out.println("Você já atirou nessa coordenada! Tente outro novaente");
                }

            } else {
                System.out.println("Tiro fora do range numeros de 1 a 10");
            }

        }//fim do while

        return false; // false para nao acertou na embaracacao
    }

   

    public boolean verificarVitoria() {

        for (int i = 0; i < this.matriz.length; i++) {
            for (int j = 0; j < this.matriz[i].length; j++) {

                if (this.matriz[i][j].equals("1")) { // se tem 1 barco vivo ainda nao venceu
                    return false;
                }
            }
        }
        return true;
    }

}
