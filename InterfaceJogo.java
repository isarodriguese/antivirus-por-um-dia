import java.util.ArrayList;

//Interface que define a exibição do jogo.
public interface InterfaceJogo {
    //Imprime o título do jogo;
    void imprimeCabecalho();
    //Desenha o tabuleiro 5x5 e o painel com informações dos jogadores;
    void imprimeTabuleiro(Tabuleiro tabuleiro, ArrayList<Jogador> jogadores);
    //Imprime uma linha do painel detalhado de um setor;
    void imprimeLinhaSetor(Setor s, int linha);
    void imprimeAtualizacoes();
    void imprimeResultado();
}