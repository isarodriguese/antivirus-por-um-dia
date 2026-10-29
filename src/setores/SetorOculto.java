import java.util.Random;

// O jogador nao sabe onde o virus esta
public class SetorOculto extends Setor {
    private static final Random aleatorio = new Random();

    public SetorOculto(int x, int y) { super(x, y); }

    @Override public String getTipo() { return "Oculto"; }
    @Override public boolean podeProcurar() { return true; }
    @Override public boolean ataqueAcerta() { return aleatorio.nextBoolean(); }
}
