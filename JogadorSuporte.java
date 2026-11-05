public class JogadorSuporte extends Jogador {
	// Valores definidos no enunciado
	private static final int ATK_INICIAL = 1;
	private static final int DEF_INICIAL = 7;
	private static final String NOME = "P2";
	private static final int CURA = 2;

	// Atributo
	private JogadorSimples p1; // Garante que Suporte só existe com Simples

	// Construtor
	public JogadorSuporte(JogadorSimples p1) {
		super(ATK_INICIAL, DEF_INICIAL, NOME);
		this.p1 = p1;
	}

	// +2 de DEF em si mesmo ou no P1 (se estiverem no mesmo setor)
	// Retorna true se curou, false se não
	public boolean recuperarDef(Jogador alvo) {
		if (alvo == this.p1) {
			if (estaoJuntos(alvo)) {
				alvo.ganharDef(CURA);
				return true;
			}
			return false;
		}
		this.ganharDef(CURA);
		return true;
	}

	// Tem habilidade especial
	public boolean temHabilidadeEspecial() {
		return true;
	}
}