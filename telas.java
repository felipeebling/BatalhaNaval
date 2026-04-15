package com.mycompany.batalhanaval;
import static com.mycompany.batalhanaval.jogo.e;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.Scanner;

public class telas {
    
    //java console
  public static JavaConsole console = new JavaConsole();
   static tabuleiro jogador1 = new tabuleiro();
   static tabuleiro jogador2 = new tabuleiro();
  public static void menu() {

        boolean val = false;
        while (val == false) {
            //
            console.limparTela();
            System.out.print("      ■────────────────────────────────┐\n");
            System.out.print("      │       MENU PRINCIPAL           │\n");
            System.out.print("      │    [1] - Iniciar               │█\n"

                    + "      │    [2] - SAIR                  │█\n");
            System.out.print("      └────────────────────────────────┘█\n");
            System.out.print("        █████████████████████████████████\n");
            System.out.println("");
            System.out.print("Opção: ");
            Scanner sc = new Scanner(System.in);

            int escolha = sc.nextInt();
            switch (escolha) {

                case 1:
                    criacao();
                    break;

                case 2:
                    val = true;
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida" + "\n" + "Por favor, escolha uma de nossas opções.");

            }

        }

    }

    public static void criacao() {
        
            console.limparTela();
            tabuleiro jogador1 = new tabuleiro();
            tabuleiro jogador2 = new tabuleiro();
          
            montarNaviosNaMatriz(jogador1);
            montarNaviosNaMatriz(jogador2);
          
            
  
    }
     public static void Mtela2() {
        
            console.limparTela();
           
          
            montarNaviosNaMatriz(jogador1);
            montarNaviosNaMatriz(jogador2);
          
            
  
    }
  
   
   
//Principal    
        public static void main(String[] args) {

        //Tela
        console.setTitle("Exemplo de telas");
        console.setBackground(Color.DARK_GRAY);
        
        menu();
    }
    
        
         public static  void montarNaviosNaMatriz(tabuleiro tab){
             System.out.println("---------------------------------------------");
    
        System.out.println("Bem Vindo ao painel para montar seu barco no tabuleiro");
             System.out.println("Jogador, qual seu nome?");
             tab.setNome(e.nextLine());
             
             
            System.out.println("---------------------------------------------");
        tab.mostraMatriz();
        
         
         System.out.println(" Adicione um Bote com 1x1 de espaco");
         bote b1 = new bote();
         tab.matriz = b1.montaBoteMatriz(tab.matriz);
         System.out.println("Tabuleiro atual:");
         tab.mostraMatriz();
         
         System.out.println(" Barco 2 = Iate com 2x1 de espaco");
         iate b2 = new iate();
         tab.matriz = b2.montaIateMatriz(tab.matriz);
         System.out.println("Tabuleiro atual:");
         tab.mostraMatriz();
         
         System.out.println(" Barco 3 = Navio com 3x1 de espaco");
         
         navio b3 = new navio();
         tab.matriz = b3.montaNavioMatriz(tab.matriz);
         System.out.println("Tabuleiro atual:");
         tab.mostraMatriz();
         
         System.out.println("---------------------------------------------");
        
     }
}
