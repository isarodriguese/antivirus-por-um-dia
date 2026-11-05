import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public abstract class Setor {
    private static final Random aleatorio = new Random();

    private final int x;
    private final int y;
    private final boolean[] portas = new boolean[Direcao.values().length];
    private boolean visitado;
    private final ArrayList<Inimigo> inimigos = new ArrayList<>();
    private final ArrayList<Jogador> jogadores = new ArrayList<>();

    public Setor(int x, int y) {
        this.x = x;
        this.y = y;
        this.visitado = false;
    }

    // varia por tipo
    public abstract String getTipo(); // normal, oculto ou privado
    public abstract boolean podeProcurar();
    public abstract boolean ataqueAcerta();

    // posicao
    public int getX() { return x; }
    public int getY() { return y; }

    public void abrirPorta(Direcao d) { portas[d.ordinal()] = true; }
    public boolean temPorta(Direcao d) { return portas[d.ordinal()]; }

    public boolean isVisitado() { return visitado; }

    // Setor inicial marca como visitado sem gerar inimigos
    public void marcarVisitado() { visitado = true; }

    // Primeira visita revela as portas e gera de 1 a 3 inimigos, retorna true se era a primeira visita
    public boolean visitar() {
        if (visitado) return false;
        visitado = true;
        gerarInimigos();
        return true;
    }

    private void gerarInimigos() {
        int quantidade = aleatorio.nextInt(3) + 1;
        for (int i = 0; i < quantidade; i++) {
            inimigos.add(new Inimigo()); // inimigo sorteia ATK=DEF de 1 a 3 no construtor
        }
    }

    // se ainda existe algum inimigo vivo no setor
    public boolean Inimigos() {
        removerMortos();
        return !inimigos.isEmpty();
    }

    public List<Inimigo> getInimigos() {
        return Collections.unmodifiableList(inimigos);
    }

    public void removerMortos() {
        inimigos.removeIf(i -> !i.estaVivo());
    }

    public void adicionarJogador(Jogador j) {
        if (!jogadores.contains(j)) jogadores.add(j);
    }

    public void removerJogador(Jogador j) { jogadores.remove(j); }

    public List<Jogador> getJogadores() {
        return Collections.unmodifiableList(jogadores);
    }
}
