import java.util.ArrayList;

public interface InterfaceJogo {
    void imprimeCabecalho();
    void imprimeTabuleiro(Tabuleiro tabuleiro, ArrayList<Jogador> jogadores);
    void imprimeLinhaSetor(Setor s, int linha);
    void imprimeAtualizacoes();
    void imprimeResultado();
}