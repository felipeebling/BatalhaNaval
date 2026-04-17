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
public class iate extends embarcacao {

    int tamanho = 2;

    public iate(int tamanho) {
        super(tamanho);
    }

    public iate() {
    }

    public static String[][] montaMatriz(String[][] matriz) {

        boolean ok = false;

        while (!ok) {
            
            String localizacao = "";
            
            while(localizacao.length()< 2 ){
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

            for (int i = 0; i < 2; i++) {
                int testeX = x;
                int testeY = y;

                if (direcao.equals("H")) {
                    testeX = x + i;
                } else if (direcao.equals("V")) {
                    testeY = y + i;
                }

                if (testeX > 0 && testeX < 11 && testeY > 0 && testeY < 11) {
                    if (!matriz[testeY][testeX].equals("-")) {
                        System.out.println("Ja esta ocupado no caminho do iate");
                        espacoLivre = false;
                        break;
                    }
                } else {
                    System.out.println("X ou Y fora do range");
                    espacoLivre = false;
                    break;
                }

            }

            if (espacoLivre) {
                for (int i = 0; i < 2; i++) {
                    if (direcao.equals("H")) {
                        matriz[y][x + i] = "1";
                    } else if (direcao.equals("V")) {
                        matriz[y + i][x] = "1";
                    }
                }
                ok = true;
            }
        }

        return matriz;
    }

}
