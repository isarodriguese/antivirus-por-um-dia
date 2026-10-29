// ataque sempre acerta e procura sempre permitida
public class SetorNormal extends Setor {
    public SetorNormal(int x, int y) { super(x, y); }

    @Override public String getTipo() { return "Normal"; }
    @Override public boolean podeProcurar() { return true; }
    @Override public boolean ataqueAcerta() { return true; }
}
