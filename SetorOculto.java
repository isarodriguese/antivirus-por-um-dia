import java.util.Random;

public class SetorOculto extends Setor {
	private Random aleatorio = new Random();

	// Construtor
	public SetorOculto(int x, int y) {
		super(x, y);
	}

	public String getTipo() {
		return "Oculto";
	}

	public boolean podeProcurar() {
		return true;
	}

	public boolean ataqueAcerta() {
		return aleatorio.nextBoolean();
	}
}
