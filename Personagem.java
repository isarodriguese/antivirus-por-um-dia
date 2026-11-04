public abstract class Personagem {
	// Atributos
	protected int atk;
	protected int def;
	protected int x;
	protected int y;

	// Construtor
	protected Personagem(int atk, int def, int x, int y) {
		this.atk = atk;
		this.def = def;
		this.x = x;
		this.y = y;
	}

	// Métodos GET
	public int getAtk() {
		return this.atk;
	}

	public int getDef() {
		return this.def;
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	// Diminui a DEF do personagem
	public void perderDef(int dano) {
		this.def -= dano;
	}

	// Ataca o alvo, abstrato pois é diferente para Inimigo e Jogador
	public abstract void atacar(Personagem alvo);

	// Verifica morte
	public boolean estaVivo() {
		if (this.def <= 0) return false;
		return true;
	}
}