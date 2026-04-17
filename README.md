Trabalho -  Batalha Naval Multiplayer (Java)

1. Objetivo
Desenvolver um simulador do jogo Batalha Naval em Java, utilizando os princípios de Programação Orientada a Objetos. O software deve permitir que dois jogadores compitam entre si em jogadas alternadas.
2. Dinâmica do Jogo
●	Fase de Preparação: O Jogador 1 posiciona sua frota secretamente; em seguida, o Jogador 2 faz o mesmo.
●	Fase de Combate: Os jogadores alternam turnos para disparar contra o tabuleiro adversário.
●	Regra de Visibilidade: Um jogador nunca deve ver a posição dos navios "vivos" do oponente, apenas o histórico de seus próprios tiros (onde acertou ou errou).
3. Funcionalidades Necessárias
1.	Limpeza de Tela: Entre o turno de um jogador e outro, o programa deve "limpar" o console (ou saltar várias linhas) para que o segundo jogador não veja o tabuleiro do primeiro.
2.	Posicionamento Manual: O sistema deve solicitar a coordenada (ex: A5) e a orientação (Horizontal ou Vertical) para cada navio.
3.	Validação de Sobreposição: O sistema não deve permitir que dois navios ocupem a mesma célula.
4.	Interface de Turno: A cada rodada, o programa deve exibir:
○	O nome do jogador atual.
○	O mapa de ataques realizados (onde o jogador já atirou).
○	O mapa da própria frota (para ver onde o inimigo o acertou).
