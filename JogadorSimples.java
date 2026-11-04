public class JogadorSimples extends Jogador {
	// Valores iniciais definidos no enunciado
	private static final int ATK_INICIAL = 2;
	private static final int DEF_INICIAL = 6;
	private static final String NOME = "P1";

	// Construtor
	public JogadorSimples() {
		super(ATK_INICIAL, DEF_INICIAL, NOME);
	}

	// Não tem habilidade especial
	public boolean temHabilidadeEspecial() {
		return false;
	}
}