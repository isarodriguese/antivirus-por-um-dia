import java.util.Random;

public class Tabuleiro {
    public static final int TAMANHO = 5;
    public static final int CENTRO = 3;

    private final Random aleatorio = new Random();
    private final Setor[][] setores = new Setor[TAMANHO + 1][TAMANHO + 1];
    private int fonteX;
    private int fonteY;

    public Tabuleiro() {
        criarSetores();
        gerarPortas();
        sortearFonte();
        getSetor(CENTRO, CENTRO).marcarVisitado(); // jogadores comecam no centro, sem inimigos
    }

    // ---- criacao ----
    private void criarSetores() {
        for (int x = 1; x <= TAMANHO; x++) {
            for (int y = 1; y <= TAMANHO; y++) {
                int sorteio = aleatorio.nextInt(10);
                if (x == CENTRO && y == CENTRO || sorteio < 6)
                    setores[x][y] = new SetorNormal(x, y);
                else if (sorteio < 8)
                    setores[x][y] = new SetorOculto(x, y);
                else
                    setores[x][y] = new SetorPrivado(x, y);
            }
        }
    }

    // Mapa de portas fixo. '1' representa porta e '0' representa parede.
    // Cada linha corresponde a x; cada caractere corresponde a y.
    private void gerarPortas() {
        String[] portasLeste = {
            "1101",
            "0110",
            "1111",
            "1011",
            "0101"
        };
        String[] portasSul = {
            "10110",
            "01111",
            "10101",
            "11010"
        };

        for (int x = 1; x <= TAMANHO; x++) {
            for (int y = 1; y < TAMANHO; y++) {
                if (portasLeste[x - 1].charAt(y - 1) == '1') {
                    ligar(x, y, Direcao.LESTE);
                }
            }
        }
        for (int x = 1; x < TAMANHO; x++) {
            for (int y = 1; y <= TAMANHO; y++) {
                if (portasSul[x - 1].charAt(y - 1) == '1') {
                    ligar(x, y, Direcao.SUL);
                }
            }
        }
    }

    // abre a porta nos dois lados (setor atual e vizinho) para ficarem consistentes
    private void ligar(int x, int y, Direcao d) {
        setores[x][y].abrirPorta(d);
        setores[x + d.getDx()][y + d.getDy()].abrirPorta(d.oposta());
    }

    // Retorna o setor de destino, ou null se houver parede ou se ainda houver inimigos no setor de origem
    // Na primeira visita o destino gera os inimigos
    public Setor mover(Jogador j, Setor origem, Direcao d) {
        if (origem.Inimigos()) return null;
        Setor destino = getVizinho(origem, d);
        if (destino == null) return null;
        origem.removerJogador(j);
        destino.adicionarJogador(j);
        destino.visitar();
        return destino;
    }

    // Coloca um jogador no setor inicial
    public void posicionarNoCentro(Jogador j) {
        getSetor(CENTRO, CENTRO).adicionarJogador(j);
    }

    private void sortearFonte() {
        do {
            fonteX = aleatorio.nextInt(TAMANHO) + 1;
            fonteY = aleatorio.nextInt(TAMANHO) + 1;
        } while (fonteX == CENTRO && fonteY == CENTRO);
    }

    private boolean dentro(int x, int y) {
        return x >= 1 && x <= TAMANHO && y >= 1 && y <= TAMANHO;
    }

    public Setor getSetor(int x, int y) {
        if (!dentro(x, y)) return null;
        return setores[x][y];
    }

    // Setor vizinho na direcao d, null se parede
    public Setor getVizinho(Setor origem, Direcao d) {
        if (!origem.temPorta(d)) return null;
        return getSetor(origem.getX() + d.getDx(), origem.getY() + d.getDy());
    }

    public boolean ehFonte(Setor s) {
        return s.getX() == fonteX && s.getY() == fonteY;
    }

    public int getFonteX() { return fonteX; }
    public int getFonteY() { return fonteY; }
}
