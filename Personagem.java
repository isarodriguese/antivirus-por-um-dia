public class Personagem {
	// Atributos
	private int atk;
	private int def;
	private int x;
	private int y; // DEPOIS verificar modif de acesso

	// Construtor
	public Personagem (int atk, int def, int x, int y) {
		this.atk = atk;
		this.def = def;
		this.x = x;
		this.y = y;
	}

	// Métodos GET
	public int getAtk () {
		return this.atk;
	}

	public int getDef () {
		return this.def;
	}

	public int getX () {
		return this.x;
	}

	public int getY () {
		return this.y;
	}

	// Diminui a DEF do personagem
	public void perderDef (int atk) {
		this.def = this.def - atk;
	}

	// Ataca o alvo
	public void atacar (Personagem alvo) {
		alvo.perderDef(this.atk);
	}

	// Verificar morte
	public boolean estaVivo () {
		if (this.def <= 0) return false;
		return true;
	}

	// DEPOIS: Comparar posições
}