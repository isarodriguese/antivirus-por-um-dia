import java.util.Random;
import java.util.List;

public abstract class Jogador extends Personagem {
	// Atributos
	protected String nome;
	private Random aleatorio = new Random();

	// Construtor
	protected Jogador(int atk, int def, String nome) {
		super(atk, def, Tabuleiro.CENTRO, Tabuleiro.CENTRO);
		this.nome = nome;
	}

	// Método GET nome
	public String getNome() {
		return this.nome;
	}

	// Usado pela procura e cura do Jogador Suporte
	public void ganharDef(int quantidade) {
		this.def += quantidade;
	}

	// Usado no mover do Tabuleiro depois que o jogador muda de setor
	public void movimentar(int novoX, int novoY) {
		this.x = novoX;
		this.y = novoY;
	}

	// Atacar
	public void atacar(Personagem alvo) {
		alvo.perderDef(this.atk);
	}

	// Procurar no setor:
	// Retorna o número sorteado, caso possa procurar no setor
	// Retorna 0, caso não possa
	public int procurar(Setor atual) {
		if (atual.podeProcurar()) {
			int numero = aleatorio.nextInt(6) + 1;

			// Sorteado: 1 a 3 = nada, 4 = +1 DEF, 5 = +2 DEF, 6 = -1 DEF para todos os vírus
			switch (numero) {
				case 4:
					ganharDef(1);
					break;
				case 5:
					ganharDef(2);
					break;
				case 6:
					List<Inimigo> inimigos = atual.getInimigos();

					for (Inimigo virus : inimigos) {
						virus.perderDef(1);
					}
					break;
				default:
					break;
			}
			return numero;
		}
		return 0;
	}

	// Define se o jogador tem habilidade especial
	public abstract boolean temHabilidadeEspecial();

	// Verifica se os jogadores estão juntos
	public boolean estaoJuntos(Jogador outro) {
		if (this.x == outro.getX() && this.y == outro.getY()) return true;
		return false;
	}
}