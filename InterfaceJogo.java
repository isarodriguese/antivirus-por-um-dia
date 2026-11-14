import java.util.ArrayList;

//Interface que define a exibição do jogo.
public interface InterfaceJogo {
    //Imprime o título do jogo;
    void imprimeCabecalho();
    //Desenha o tabuleiro 5x5 e o painel com informações dos jogadores;
    void imprimeTabuleiro(Tabuleiro tabuleiro, ArrayList<Jogador> jogadores);
    // Ciclo e Turno
    void imprimeCicloTurno(int tipo, int cicloAtual, int maxCiclos, Jogador j);
    // Menus de Ação do Turno
    void imprimeMenuAcao(boolean temInimigos, Jogador j, Setor setor, int acao);
    // Combate de Jogador e Inimigo
    void imprimeCombate(int tipo, Jogador alvoJogador, Inimigo alvoInimigo, int indiceVirus, int defAntes, boolean acertou);
    // Ações (Procurar, Recuperar Defesa e Mover)
    void imprimeAcoes(int tipo, Jogador j, Jogador p1, Setor setor, int numeroDado, int inimigosEliminados);
    // Entrada e Mensagens de Validação/Erro
    void imprimeEntradaValidacao(int tipo, int opcaoMax);
    // Resultado final do jogo
    void imprimeResultado(boolean vitoria, String fimDeJogo);
}