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

    public static String[][] montaMatriz(String[][] matriz) {

        boolean ok = false;

        while (!ok) {

           String localizacao = "";
            
            while(localizacao.length()< 2 ){ // aqui deu muito erro quando so digitava 1 char 
            System.out.println("Digite a posicao inicial Ex A9");
             localizacao = e.nextLine().toUpperCase();
            }

            System.out.println("Digite a direcao (H para Horizontal, V para Vertical)");
            String direcao = e.nextLine().toUpperCase();
            int x = 0;
            int y = 0;
            char x1 = localizacao.charAt(0);
            char y1 = localizacao.charAt(1);

            if (localizacao.endsWith("10")) {
                y = 10;
            } else {
                y = Character.getNumericValue(y1);
            }

            for (int k = 0; k < abc.length; k++) {
                if (x1 == abc[k]) {
                    x = k + 1;

                }
            }

            boolean espacoLivre = true;

            for (int f = 0; f < 3; f++) { //comeca o for com f para ir avancado e verifcando cada posicao
                int testeX = x;
                int testeY = y;

                if (direcao.equals("H")) {
                    testeX = x + f; //soma no for se for horizontal
                } else if (direcao.equals("V")) {
                    testeY = y + f;//soma no for se for vertical
                }

                if (testeX > 0 && testeX < 11 && testeY > 0 && testeY < 11) {
                    if (!matriz[testeY][testeX].equals("-")) {
                        System.out.println("Ja esta ocupado no caminho do navio");
                        espacoLivre = false;
                        break; // se achou 1 no caminho ja para
                    }
                } else {
                    System.out.println("X ou Y fora do range");
                    espacoLivre = false;
                    break;
                }
            }

            if (espacoLivre) { //quando livre aceita as posicoes 
                for (int o = 0; o < 3; o++) {
                    if (direcao.equals("H")) {
                        matriz[y][x + o] = "1";
                    } else if (direcao.equals("V")) {
                        matriz[y + o][x] = "1";
                    }
                }
                ok = true;
            }

        }
        return matriz;
    }

}
