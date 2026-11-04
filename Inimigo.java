import java.util.Random;

public class Inimigo extends Personagem {
	// Atributo
	private Random aleatorio = new Random();

	// Construtor
	public Inimigo(int x, int y) {
		super(0, 0, x, y); // valores provisórios de ATK e DEF, são sorteados abaixo
		int inicial = aleatorio.nextInt(3) + 1;
		this.atk = inicial;
		this.def = inicial;
	}

	// Dado:
	// Número par = acerta ataque
	// Número ímpar = erra ataque
	public void atacar(Personagem alvo) {
		int numero = aleatorio.nextInt(6) + 1;
		if (numero % 2 == 0) {
			alvo.perderDef(this.atk);
		}
	}
}