import java.util.Random;

public class Tabuleiro {
	// Constantes
	public static final int TAMANHO = 5;
	public static final int CENTRO = 3;

	// Atributos
	private Random aleatorio = new Random();
	private Setor[][] setores = new Setor[TAMANHO + 1][TAMANHO + 1];
	private int fonteX;
	private int fonteY;

	// Construtor
	public Tabuleiro() {
		criarSetores();
		criarPortas();
		sortearFonte();
		getSetor(CENTRO, CENTRO).marcarVisitado(); // os jogadores começam no centro, sem inimigos
	}

	// Sorteia o tipo de cada setor
	private void criarSetores() {
		for (int x = 1; x <= TAMANHO; x++) {
			for (int y = 1; y <= TAMANHO; y++) {
				int sorteio = aleatorio.nextInt(10);
				if (x == CENTRO && y == CENTRO || sorteio < 6) {
					setores[x][y] = new SetorNormal(x, y);
				} else if (sorteio < 8) {
					setores[x][y] = new SetorOculto(x, y);
				} else {
					setores[x][y] = new SetorPrivado(x, y);
				}
			}
		}
	}

	// '1' representa porta e '0' representa parede
	private void criarPortas() {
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

	// Abre a porta nos dois lados (setor atual e vizinho)
	private void ligar(int x, int y, int direcao) {
		int vizinhoX = x + Direcao.getDx(direcao);
		int vizinhoY = y + Direcao.getDy(direcao);
		setores[x][y].abrirPorta(direcao);
		setores[vizinhoX][vizinhoY].abrirPorta(Direcao.oposta(direcao));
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

	// Retorna o setor da posição, null se estiver fora
	public Setor getSetor(int x, int y) {
		if (!dentro(x, y)) return null;
		return setores[x][y];
	}

	// Retorna o setor vizinho na direção, null se for parede
	public Setor getVizinho(Setor origem, int direcao) {
		if (!origem.temPorta(direcao)) return null;
		return getSetor(origem.getX() + Direcao.getDx(direcao), origem.getY() + Direcao.getDy(direcao));
	}

	public void posicionarNoCentro(Jogador j) {
		getSetor(CENTRO, CENTRO).adicionarJogador(j);
	}

	// Move o jogador pela porta e retorna o setor de destino
	public Setor mover(Jogador j, Setor origem, int direcao) {
		if (origem.Inimigos()) return null;
		Setor destino = getVizinho(origem, direcao);
		if (destino == null) return null;

		origem.removerJogador(j);
		destino.adicionarJogador(j);
		j.movimentar(destino.getX(), destino.getY());
		destino.visitar();
		return destino;
	}

	// Verifica se o setor é a fonte de infecção
	public boolean ehFonte(Setor s) {
		return s.getX() == fonteX && s.getY() == fonteY;
	}

	public int getFonteX() {
		return fonteX;
	}

	public int getFonteY() {
		return fonteY;
	}
}
