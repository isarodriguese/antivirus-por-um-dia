
// Direcoes possiveis de uma porta
public enum Direcao {
    NORTE(-1, 0, "Norte"),
    SUL(1, 0, "Sul"),
    LESTE(0, 1, "Leste"),
    OESTE(0, -1, "Oeste");

    private final int dx;
    private final int dy;
    private final String nome;

    Direcao(int dx, int dy, String nome) {
        this.dx = dx;
        this.dy = dy;
        this.nome = nome;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }
    public String getNome() { return nome; }

    public Direcao oposta() {
        switch (this) {
            case NORTE: return SUL;
            case SUL:   return NORTE;
            case LESTE: return OESTE;
            default:    return LESTE;
        }
    }
}
