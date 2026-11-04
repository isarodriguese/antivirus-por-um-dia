public class JogadorSuporte extends Jogador {
	// Valores iniciais definidos no enunciado
	private static final int ATK_INICIAL = 1;
	private static final int DEF_INICIAL = 7;
	private static final String NOME = "P2";

	// Atributo
	private JogadorSimples p1; // garante que Suporte só existe com Simples

	// Construtor
	public JogadorSuporte(JogadorSimples p1) {
		super(ATK_INICIAL, DEF_INICIAL, NOME);
		this.p1 = p1;
	}

	public void recuperarDef() {
		// DEPOIS
	}

	// Tem habilidade especial
	public boolean temHabilidadeEspecial() {
		return true;
	}
}