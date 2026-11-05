// nao e possivel procurar
public class SetorPrivado extends Setor {
    public SetorPrivado(int x, int y) { super(x, y); }

    @Override public String getTipo() { return "Privado"; }
    @Override public boolean podeProcurar() { return false; }
    @Override public boolean ataqueAcerta() { return true; }
}
