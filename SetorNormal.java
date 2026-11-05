
public class SetorNormal extends Setor {
	// Construtor
	public SetorNormal(int x, int y) {
		super(x, y);
	}

	public String getTipo() {
		return "Normal";
	}

	public boolean podeProcurar() {
		return true;
	}

	public boolean ataqueAcerta() {
		return true;
	}
}
