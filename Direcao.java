// X representa a linha e Y representa a coluna.
public class Direcao {
	// Constantes
	public static final int NORTE = 0;
	public static final int SUL = 1;
	public static final int LESTE = 2;
	public static final int OESTE = 3;
	public static final int TOTAL = 4;

	// Deslocamento na linha
	public static int getDx(int direcao) {
		if (direcao == NORTE) return -1;
		if (direcao == SUL) return 1;
		return 0;
	}

	// Deslocamento na coluna
	public static int getDy(int direcao) {
		if (direcao == LESTE) return 1;
		if (direcao == OESTE) return -1;
		return 0;
	}

	public static String getNome(int direcao) {
		if (direcao == NORTE) return "Norte";
		if (direcao == SUL) return "Sul";
		if (direcao == LESTE) return "Leste";
		if (direcao == OESTE) return "Oeste";
		return "Direcao invalida";
	}

	public static int oposta(int direcao) {
		if (direcao == NORTE) return SUL;
		if (direcao == SUL) return NORTE;
		if (direcao == LESTE) return OESTE;
		if (direcao == OESTE) return LESTE;
		return -1;
	}
}
