import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Setor {
	// Atributos
	private int x;
	private int y;
	private boolean[] portas;
	private boolean visitado;
	private ArrayList<Inimigo> inimigos;
	private ArrayList<Jogador> jogadores;
	private Random aleatorio = new Random();

	// Construtor
	public Setor(int x, int y) {
		this.x = x;
		this.y = y;
		this.portas = new boolean[Direcao.TOTAL];
		this.visitado = false;
		this.inimigos = new ArrayList<>();
		this.jogadores = new ArrayList<>();
	}

	// Varia por tipo de setor
	public abstract String getTipo();
	public abstract boolean podeProcurar();
	public abstract boolean ataqueAcerta();

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	public boolean foiVisitado() {
		return this.visitado;
	}

	// Portas
	public void abrirPorta(int direcao) {
		this.portas[direcao] = true;
	}

	public boolean temPorta(int direcao) {
		if (direcao < 0 || direcao >= Direcao.TOTAL) return false;
		return this.portas[direcao];
	}

	public boolean portaVisivel(int direcao) {
		return this.visitado && temPorta(direcao);
	}

	// Setor inicial: marca como visitado sem gerar inimigos
	public void marcarVisitado() {
		this.visitado = true;
	}

	// Primeira visita: gera de 1 a 3 inimigos
	// Retorna true se era a primeira visita
	public boolean visitar() {
		if (this.visitado) return false;
		this.visitado = true;
		gerarInimigos();
		return true;
	}

	private void gerarInimigos() {
		int quantidade = aleatorio.nextInt(3) + 1;
		for (int i = 0; i < quantidade; i++) {
			this.inimigos.add(new Inimigo(this.x, this.y));
		}
	}

	// Remove os inimigos mortos
	public void removerMortos() {
		for (int i = this.inimigos.size() - 1; i >= 0; i--) {
			if (!this.inimigos.get(i).estaVivo()) {
				this.inimigos.remove(i);
			}
		}
	}

	// Limpa os mortos e retorna true se ainda existe inimigo vivo no setor
	public boolean Inimigos() {
		removerMortos();
		return !this.inimigos.isEmpty();
	}

	// Retorna uma cópia da lista
	public List<Inimigo> getInimigos() {
		return new ArrayList<>(this.inimigos);
	}

	// Jogadores presentes no setor
	public void adicionarJogador(Jogador j) {
		if (!this.jogadores.contains(j)) {
			this.jogadores.add(j);
		}
	}

	public void removerJogador(Jogador j) {
		this.jogadores.remove(j);
	}

	public List<Jogador> getJogadores() {
		return new ArrayList<>(this.jogadores);
	}

	public boolean temJogadores() {
		return !this.jogadores.isEmpty();
	}
}
