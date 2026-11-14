import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogo {
	// Atributos
    private static final int MAX_CICLOS = 25;
    private ArrayList<Jogador> jogadores; 
    private Tabuleiro tabuleiro;
    private InterfaceJogo interfaceJogo;
    private int cicloAtual; 
    private boolean modoJogo;
    private boolean vitoria;
    private String fimDeJogo;
    private Scanner teclado;
	private Random aleatorio = new Random();

    // Construtor
    public Jogo() {
        tabuleiro = new Tabuleiro(); 
        interfaceJogo = new InterfaceTerminal();

        JogadorSimples p1 = new JogadorSimples(); 
        JogadorSuporte p2 = new JogadorSuporte(p1); 

        jogadores = new ArrayList<>();
        jogadores.add(p1);
        jogadores.add(p2);

        tabuleiro.posicionarNoCentro(p1);
        tabuleiro.posicionarNoCentro(p2);

        cicloAtual = 0;
        modoJogo = true;
        vitoria = false;
        teclado = new Scanner(System.in);
    }

    public void executaJogo() {
        while(modoJogo){
            cicloAtual = cicloAtual + 1;
            interfaceJogo.imprimeCicloTurno(1, cicloAtual, MAX_CICLOS, null);
            for(Jogador j : jogadores){
                if (j.estaVivo() && modoJogo) 
                    turnoJogador(j);
            }
            if(modoJogo)
                turnoInimigo();

            verificaFimCiclo();
        }

        exibeResultado();
    }

    public void verificaFimCiclo() {
        if(!modoJogo)
            return;

        if(jogadoresMortos()) {
            modoJogo = false;
            fimDeJogo = "jogadores eliminados.";
        }
        else if(cicloAtual >= MAX_CICLOS) {
            modoJogo = false;
            fimDeJogo = "limite de ciclos atingidos.";
        }
    }

    private boolean jogadoresMortos() {
        for(Jogador j : jogadores) {
            if(j.estaVivo()) 
                return false;
        }

        return true;
    }

    private void exibeResultado() {
        interfaceJogo.imprimeResultado(vitoria, fimDeJogo);
        teclado.close();
    }

    private void turnoJogador(Jogador j) {
        Setor setor = tabuleiro.getSetor(j.getX(), j.getY()); 

        interfaceJogo.imprimeCicloTurno(2, 0, 0, j);
        interfaceJogo.imprimeCabecalho();
        interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
        if(setor.Inimigos())
			turnoComInimigos(j, setor, 1);
        else
			turnoSemInimigos(j, setor, 1);
    }

    private void turnoSemInimigos(Jogador j, Setor setor, int acaoAtual){
        int acao = acaoAtual;
        while(acao <= 2){
            interfaceJogo.imprimeCicloTurno(3, 0, 0, null);
            if(acao == 2){
                interfaceJogo.imprimeCabecalho();
                interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
            }
            interfaceJogo.imprimeMenuAcao(false, j, setor, acao);
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1){ 
                opcaoMaxAcao = 3;
            }

            int opcaoAcao = lerOpcao(opcaoMaxAcao, 1, setor);
            acao = acao + 1;
            switch(opcaoAcao){
                case 1:
                    procurarNoSetor(j, setor);
                    break;
                case 2:
                    setor = moverJogador(j, setor);
					if(!modoJogo) return;   // o jogador encontrou a fonte
                    if(setor.Inimigos()){
                        if(acao <= 2)
                            turnoComInimigos(j, setor, acao);
                        return;
                    }
                    break;
                case 3:
                    recuperarDefesa(j);
                    return;               
            }
        }
    }

    private void turnoComInimigos(Jogador j, Setor setor, int acaoAtual) {
        int acao = acaoAtual;
        while(acao <= 2){
            if(!setor.Inimigos()){
                turnoSemInimigos(j, setor, acao);
                return;
            }
            interfaceJogo.imprimeCicloTurno(3, 0, 0, null);
            if(acao == 2){
                interfaceJogo.imprimeCabecalho();
                interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
            }
            interfaceJogo.imprimeMenuAcao(true, j, setor, acao);
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1) { 
                opcaoMaxAcao = 3;
            }    

            int opcaoAcao = lerOpcao(opcaoMaxAcao, 2, setor);

            acao = acao + 1;
            switch(opcaoAcao) {
                case 1:
                    atacarVirus(j, setor);
                    break;
                case 2:
                    procurarNoSetor(j, setor); 
                    break;
                case 3:
                    recuperarDefesa(j);
                    return;                
            }
        }
    }

    private void turnoInimigo(){
        boolean houveAtaque = false;
        interfaceJogo.imprimeCicloTurno(4, 0, 0, null);

        for(int x = 1; x <= Tabuleiro.TAMANHO; x++){
            for(int y = 1; y <= Tabuleiro.TAMANHO; y++){
                Setor setor = tabuleiro.getSetor(x,y);

                List<Jogador> alvos = jogadoresVivos(setor);
                List<Inimigo> inimigos = setor.getInimigos();
                for(int i = 0; i < inimigos.size(); i++){
                    Inimigo virus = inimigos.get(i);
                    for(Jogador alvo : alvos){
						if(!alvo.estaVivo()) continue; //verifica se jogador está vivo, se não estiver não ataca
                        houveAtaque = true;
                        int defAntes = alvo.getDef();
                        virus.atacar(alvo);

                        interfaceJogo.imprimeCombate(2, alvo, virus, i + 1, defAntes, false);
                        if(!alvo.estaVivo()) {
                            setor.removerJogador(alvo);
                            String nomealvo = alvo.getNome();
                            String p1 = "P1";
                            if(nomealvo.equals(p1)){
                                modoJogo = false;
                                fimDeJogo = "P1 foi eliminado";
                            }

                            interfaceJogo.imprimeCombate(3, alvo, null, 0, 0, false);
                        }
                    }
                }
            }
        }

        if(!houveAtaque)
            interfaceJogo.imprimeCombate(4, null, null, 0, 0, false);
    }

    private List<Jogador> jogadoresVivos(Setor setor){
        List<Jogador> vivos = new ArrayList<>();
        for(Jogador j : setor.getJogadores())
            if(j.estaVivo())
                vivos.add(j);

        return vivos;
    }

    private void atacarVirus(Jogador j, Setor setor) {
        List<Inimigo> inimigos = setor.getInimigos();
        int indiceAlvo = aleatorio.nextInt(inimigos.size());
        Inimigo alvo = inimigos.get(indiceAlvo); // Pega um inimigo aleatório

        if(setor.ataqueAcerta()) {
            j.atacar(alvo);
            interfaceJogo.imprimeCombate(1, null, alvo, indiceAlvo + 1, 0, true);
        }
        else
            interfaceJogo.imprimeCombate(1, null, alvo, indiceAlvo + 1, 0, false);
        
        setor.removerMortos();
    }

    private int lerOpcao(int opcaoMax, int opcaoProcurar, Setor setor){
        interfaceJogo.imprimeEntradaValidacao(1, 0);
        int opcao = lerInt();
        while(opcao < 1 || opcao > opcaoMax || (opcao == opcaoProcurar && !setor.podeProcurar())){
            if(opcao == opcaoProcurar && !setor.podeProcurar())
                interfaceJogo.imprimeEntradaValidacao(2, 0);
            else
                interfaceJogo.imprimeEntradaValidacao(3, opcaoMax);
            opcao = lerInt();
        }
        return opcao;
    }

    private void recuperarDefesa(Jogador j) {
        JogadorSuporte suporte = (JogadorSuporte) j;
        Jogador p1 = jogadores.get(0);
        
        interfaceJogo.imprimeAcoes(3, j, p1, null, 0, 0);
        interfaceJogo.imprimeEntradaValidacao(1, 0);
        int opcaoDef = lerInt();
        while(opcaoDef < 1 || opcaoDef > 2 || (opcaoDef == 2 && !(p1.estaVivo() && j.estaoJuntos(p1)))){
            if(opcaoDef == 2 && !(p1.estaVivo() && j.estaoJuntos(p1)))
                interfaceJogo.imprimeEntradaValidacao(4, 0);
            else
                interfaceJogo.imprimeEntradaValidacao(3, 2);
            opcaoDef = lerInt();
        }
        Jogador alvo;
        if(opcaoDef == 1)
            alvo = j;
        else
            alvo = p1;

		suporte.recuperarDef(alvo);
        interfaceJogo.imprimeAcoes(4, alvo, null, null, 0, 0);
    }

	private void procurarNoSetor(Jogador j, Setor atual) {
		teclado.nextLine();
		interfaceJogo.imprimeAcoes(1, null, null, null, 0, 0);
		teclado.nextLine();

		int inimigosAntes = atual.getInimigos().size();
		int numero = j.procurar(atual);
		atual.removerMortos();
		int inimigosEliminados = inimigosAntes - atual.getInimigos().size();

		interfaceJogo.imprimeAcoes(2, j, null, null, numero, inimigosEliminados);
	}

    private Setor moverJogador(Jogador j, Setor setororigem){
        interfaceJogo.imprimeAcoes(5, null, null, setororigem, 0, 0);
        interfaceJogo.imprimeEntradaValidacao(1, 0);
        int direcaoescolhida = lerInt() - 1;
        while(direcaoescolhida < 0 || direcaoescolhida >= Direcao.TOTAL || !setororigem.temPorta(direcaoescolhida)){
            interfaceJogo.imprimeEntradaValidacao(5, 0);
            direcaoescolhida = lerInt() - 1;
        }

        Setor setordestino = tabuleiro.mover(j, setororigem, direcaoescolhida);
        if(setordestino == null){
            interfaceJogo.imprimeEntradaValidacao(6, 0);
            return setororigem;
        }

        if(tabuleiro.ehFonte(setordestino)){
            interfaceJogo.imprimeAcoes(6, null, null, null, 0, 0);
            vitoria = true;
            modoJogo = false;
            fimDeJogo = j.getNome() + " encontrou a fonte de infecção.";
        } else {
            interfaceJogo.imprimeAcoes(7, j, null, setordestino, 0, 0);
        }
        return setordestino;
    }

	// Se o usuário digita algo que não é número, pede pra digitar de novo
	private int lerInt() {
		while (!teclado.hasNextInt()) {
			interfaceJogo.imprimeEntradaValidacao(7, 0);
			teclado.nextLine(); // descarta o que foi digitado
		}
		return teclado.nextInt();
	}
}