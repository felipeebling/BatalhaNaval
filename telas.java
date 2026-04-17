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

    public static void menu() throws InterruptedException {

        boolean val = false;
        while (val == false) {
            //
            console.limparTela();
            muitoEspaco();
            System.out.println("            |    |    |                 \n"
                    + "           )_)  )_)  )_)              \n"
                    + "          )___))___))___)\\            \n"
                    + "         )____)____)_____)\\\\\n"
                    + "       _____|____|____|____\\\\\\__\n"
                    + "-------\\                   /-------\n"
                    + "^^^^^ ^^^^^^^^^^^^^^^^^^^^^\n"
                    + "  ^^^^      ^^^^     ^^^    ^^\n"
                    + "       ^^^^      ^^^");

            Thread.sleep(1000);
            System.out.println("┌────────────────────────────────┐");
            System.out.println("│         Batalha Naval          │");
            System.out.println("│    [1] - Cadastrar Jogadores   │█");
            System.out.println("│    [2] - Vamos Jogar           │█");
            System.out.println("│    [3] - Sair                  │█");
            System.out.println("└────────────────────────────────┘█");
            System.out.println("  █████████████████████████████████");
            System.out.println();
            System.out.print("Opção: ");
            Scanner sc = new Scanner(System.in);

            int escolha = sc.nextInt();
            switch (escolha) {

                case 1:
                    criacao();
                    break;

                case 2:
                    conta();
                    jogar();
                    break;
                case 3:
                    val = true;
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida" + "\n" + "Por favor, escolha uma de nossas opções.");

            }

        }

    }

    public static void turno(tabuleiro atacante, tabuleiro defensor) throws InterruptedException {
       boolean acertou; 

    do {
        System.out.println("\n=========================================");
        System.out.println("Vez de: " + atacante.getNome() + " | Você deverá atacar o campo inimigo!");
        System.out.println("=========================================\n");
        
        System.out.println("Seu Tabuleiro: ");
        atacante.mostraMatriz();
        System.out.println("");
        
        defensor.mostraTabuleiroInimigo();
        System.out.println("");
        
        acertou = defensor.recebeTiro();  // Atirar
        Thread.sleep(1500); 

        if (acertou) {
           
            if (defensor.verificarVitoria()) {
                break; //ganhou parou
            }
            
        System.out.println("Preparando os canhões para o próximo disparo...");
             conta();
           
            muitoEspaco(); 
        }
        
    } while (acertou); 

    // Só exibe a mensagem de passar a vez se o jogo NÃO tiver acabado
    if (!defensor.verificarVitoria()) {
        System.out.println("Passando a vez para o próximo jogador...");
        
        muitoEspaco();
        conta();
    }

    }

    
    public static void conta()throws InterruptedException{
        for (int i = 0; i < 3; i++) {
                 Thread.sleep(1000);
                 System.out.println(i+1);
                
            }
    }
    public static void jogar() throws InterruptedException {
        boolean jogoRolando = true;
        console.limparTela();
        System.out.println("A BATALHA VAI COMEÇAR!");
        Thread.sleep(1500);

        while (jogoRolando) {

            turno(jogador1, jogador2);// o 1 ataca o 2

            if (jogador2.verificarVitoria()) { //apos jogar verificar se ganhou
                muitoEspaco();
                System.out.println("PARABÉNS! O " + jogador1.getNome() + " DESTRUIU A FROTA INIMIGA E VENCEU O JOGO!");
                Thread.sleep(3000);
                ganhou();
                break;
            }

            turno(jogador2, jogador1); // o 2 ataca o 1

            if (jogador1.verificarVitoria()) {//apos jogar verificar se ganhou
               muitoEspaco();
                System.out.println("PARABÉNS! O " + jogador2.getNome() + " DESTRUIU A FROTA INIMIGA E VENCEU O JOGO!");
                Thread.sleep(3000);
                ganhou();
                break;
            }
        }
        System.out.println("Fim do Jogo");
    }

    public static void criacao() throws InterruptedException {

        console.limparTela();
        jogador1 = new tabuleiro();
        jogador2 = new tabuleiro();

        montarNaviosNaMatriz(jogador1);

        muitoEspaco();
        
        montarNaviosNaMatriz(jogador2);

    }

    public static void muitoEspaco() throws InterruptedException {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }

    }

    

//Principal    
    public static void main(String[] args) throws InterruptedException {

        //Tela
        console.setTitle("Exemplo de telas");
        console.setBackground(Color.BLACK);
        menu();
    }

    public static void montarNaviosNaMatriz(tabuleiro tab) throws InterruptedException {

        System.out.println();

        System.out.println("Bem Vindo ao painel para montar seu barco no tabuleiro");
        System.out.println();
        System.out.println("Marinheiro, qual seu nome?");
        tab.setNome(e.nextLine());

        System.out.println("---------------------------------------------");
        System.out.println(tab.getNome() + " Esse e o seu tabuleiro!");
        System.out.println();
        tab.mostraMatriz();
        System.out.println();

        System.out.println("Vamos adicionar 2 botes");
        System.out.println();
        
        for (int i = 0; i < 2; i++) {
            System.out.println();
            System.out.println("Adicione o " + (i + 1) + "º Bote com 1x1 de espaco");
            bote b1 = new bote();
            tab.matriz = b1.montaMatriz(tab.matriz);
            System.out.println("Tabuleiro atual:");
            System.out.println();
            tab.mostraMatriz();
        }
        System.out.println();
        System.out.println("Vamos adicionar 2 iates");
        System.out.println();
        
        for (int i = 0; i < 2; i++) {
            System.out.println();
            System.out.println("Adicione o " + (i + 1) + "º Iate com 2x1 de espaco");
            iate b2 = new iate();
            tab.matriz = b2.montaMatriz(tab.matriz);
            System.out.println();
            System.out.println("Tabuleiro atual:");
            System.out.println();
            tab.mostraMatriz();
        }
        System.out.println();
        System.out.println("Vamos adicionar 2 Navios");
        System.out.println();
        
        for (int i = 0; i < 2; i++) {
            System.out.println();
            System.out.println("Adicione o " + (i + 1) + "º Navio com 3x1 de espaco");

            navio b3 = new navio();
            tab.matriz = b3.montaMatriz(tab.matriz);
            System.out.println();
            System.out.println("Tabuleiro atual:");
            System.out.println();
            tab.mostraMatriz();
        }
        System.out.println("---------------------------------------------");

    }
    
    public static void ganhou() throws InterruptedException{
        
        System.out.println(" ___________________    . , ; . \n" +
                          "(___________________|~~~~~X.;' .\n" +
                          "                      ' `\" ' `  \n" +
                             "                            ");
        
        Thread.sleep(2500);
       
        System.out.println(" ___________________    , ; . \n" +
                          "(___________________|~~~X.;' .\n" +
                          "                      `\" ' `  \n" +
                             "                            ");
       
         Thread.sleep(1500);
          
        System.out.println(" ___________________    , ; . \n" +
                          "(___________________|~X.;' .\n" +
                          "                      `\" ' `  \n" +
                             "                            ");
      
        
        
        Thread.sleep(1500);
         
        
        System.out.println("      _ ._  _ , _ ._     \n" +
"    (_ ' ( `  )_  .__)   \n" +
"  ( (  (    )   `)  ) _) \n" +
" (__ (_   (_ . _) _) ,__)\n" +
"     `~~`\\ ' . /`~~`     \n" +
"          ;   ;          \n" +
"          /   \\          \n" +
"_________/_ __ \\_________");
        
        Thread.sleep(1500);
         muitoEspaco();
        
        System.out.println("    ___________  \n" +
"   '._==_==_=_.' \n" +
"   .-\\:      /-. \n" +
"  | (|:.     |) |\n" +
"   '-|:.     |-' \n" +
"     \\::.    /   \n" +
"      '::. .'    \n" +
"        ) (      \n" +
"      _.' '._    \n" +
"     `\"\"\"\"\"\"\"`    ");
        
         Thread.sleep(2500);
        
    }
}
