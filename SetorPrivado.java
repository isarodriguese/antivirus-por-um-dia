// Restrição: não é possível procurar neste setor
public class SetorPrivado extends Setor {
	// Construtor
	public SetorPrivado(int x, int y) {
		super(x, y);
	}

	public String getTipo() {
		return "Privado";
	}

	public boolean podeProcurar() {
		return false;
	}

	public boolean ataqueAcerta() {
		return true;
	}
}
