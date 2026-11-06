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
            System.out.println();
            System.out.println("----Ciclo: " + cicloAtual + "/25----");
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
        System.out.println("----FIM DE JOGO----");
        System.out.println("Motivo: " + fimDeJogo);
        if(vitoria)
            System.out.println("Parabéns!!");
        else
            System.out.println("Derrota...");
        
        teclado.close();
    }

    private void turnoJogador(Jogador j) {
        Setor setor = tabuleiro.getSetor(j.getX(), j.getY()); 

        System.out.println("\nVez do jogador: " + j.getNome());
        interfaceJogo.imprimeCabecalho();
        interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
        if(setor.Inimigos())
			turnoNovoSetor(j, setor, 2);
        //else if(!setor.Inimigos() && !setor.foiVisitado())
        //   turnoLivre(j, setor);
        else
			turnoSetorVisitado(j, setor);
    }

    private void turnoSetorVisitado(Jogador j, Setor setor){
        int acao = 1;
        while(acao <= 2){
            System.out.println();
            System.out.println("1 - Procurar\n2- Mover");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1){ 
                System.out.println("3 - Recuperar defesa");
                opcaoMaxAcao = 3;
            }

            System.out.println("Digite a opção: ");
            int opcaoAcao = teclado.nextInt();
            while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao) {
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
                opcaoAcao = teclado.nextInt();
            }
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
                            turnoNovoSetor(j, setor, 1);
                        return;
                    }
                    break;
                case 3:
                    recuperarDefesa(j);
                    return;               
            }
        }
    }

    private void turnoNovoSetor(Jogador j, Setor setor, int acoes) {
        int acao = 1;
        while(acao <= acoes){
            if(!setor.Inimigos()){ 
                System.out.println();
                interfaceJogo.imprimeCabecalho();
                interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
                System.out.println("1 - Procurar\n2 - Mover");
                System.out.println("Digite a opção: ");
                int opcao = teclado.nextInt();
                while(opcao < 1 || opcao > 2){
                    System.out.println("Opção inválida, escolha entre 1 e 2: ");
                    opcao = teclado.nextInt();
                }
				acao = acao + 1; 
                if(opcao == 1)
                    procurarNoSetor(j, setor);
                else {
                    setor = moverJogador(j, setor);
					if(!modoJogo) return;
				}
                continue;
            }

            System.out.println();
            System.out.println("ação " + acao + "/" + acoes +  " do jogador " + j.getNome());
            System.out.println("1 - Atacar\n2 - Procurar");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1 && acoes == 2) { 
                System.out.println("3 - Recuperar defesa");
                opcaoMaxAcao = 3;
            }    

            System.out.println("Digite a opção: ");
            int opcaoAcao = teclado.nextInt();
            while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao) {
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
                opcaoAcao = teclado.nextInt();
            }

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

                        if(alvo.getDef() < defAntes)
                            System.out.println("Vírus atacou! DEF antes: " + defAntes + " DEF agora: " + alvo.getDef());
                        
                        if(!alvo.estaVivo())
                            setor.removerJogador(alvo);
                            System.out.println("Jogador alvo eliminado.");
                    }
                }
            }
        }

        if(!houveAtaque)
            System.out.println("Nenhum vírus atacou neste ciclo.");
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
        Inimigo alvo = inimigos.get(aleatorio.nextInt(inimigos.size())); // Pega um inimigo aleatório

        if(setor.ataqueAcerta()) {
            j.atacar(alvo);
            System.out.println("Alvo atingido! DEF do vírus: " + alvo.getDef());
        }
        else
            System.out.println("O ataque falhou.");
        
        setor.removerMortos();
        interfaceJogo.imprimeCabecalho();
        interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
    }

    /*private void turnoLivre(Jogador j, Setor setor) {
        int acao = 1;
        while(acao <= 2){
            System.out.println("1 - Mover\n2 - Procurar");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial()){ 
                System.out.println("3 - Recuperar defesa");
                opcaoMaxAcao = 3;
            }   

            System.out.println("Digite a opção: ");
            int opcaoAcao = teclado.nextInt();
            while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao) {
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
                opcaoAcao = teclado.nextInt();
            }
            acao = acao + 1;
            switch(opcaoAcao){
                case 1:
                    moverJogador(j, setor);
                    break;
                case 2:
                    procurarNoSetor(j, setor);
                    break;
                case 3:
                    recuperarDefesa(j);
                    return;                
            }
        }    
    }*/

    private void recuperarDefesa(Jogador j) {
        JogadorSuporte suporte = (JogadorSuporte) j;

        System.out.println("Recuperar defesa de:\n1- P2 (Você)\n2- P1");
        int escolhaDef = teclado.nextInt();

        Jogador alvo;
        if(escolhaDef == 1)
            alvo = j;
        else
            alvo = jogadores.get(0);
        
        if(suporte.recuperarDef(alvo))
            System.out.println("Jogador com defesa recuperada!");
        else
            System.out.println("P1 não está neste setor, não foi possível recuperar a defesa."); //nesse ou neste?
    }

	private void procurarNoSetor(Jogador j, Setor atual) {
		teclado.nextLine();
		System.out.println("Digite Enter para rolar o dado!");
		teclado.nextLine();

		int numero = j.procurar(atual);
		atual.removerMortos();

		System.out.print("Você tirou "+numero+" e ");
		switch (numero) {
			case 4:
				System.out.println("ganhou 1 de DEF!");
				break;
			case 5:
				System.out.println("ganhou 2 de DEF!");
				break;
			case 6:
				System.out.println("fez todos os inimigos perderem 1 de DEF!");
				break;
			default:
				System.out.println("não ganhou nada.");
				break;
		}
	}

    private Setor moverJogador(Jogador j, Setor setororigem){
        System.out.println("Direções:");
        for(int d = 0; d < Direcao.TOTAL; d++)
            if(setororigem.temPorta(d))
                System.out.println(d+1 + " - " + Direcao.getNome(d));
                
        System.out.println("Digite a opção: ");
        int direcaoescolhida = teclado.nextInt() - 1;
        while(!setororigem.temPorta(direcaoescolhida)){
            System.out.println("Não há portas nessa direção.");
            direcaoescolhida = teclado.nextInt() - 1;
        }

        Setor setordestino = tabuleiro.mover(j, setororigem, direcaoescolhida);
        if(setordestino == null){
            System.out.println("Não foi possível mover.");
            return setororigem;
        }

        if(tabuleiro.ehFonte(setordestino)){
            System.out.println("Você encontrou a fonte de infecção");
            vitoria = true;
            modoJogo = false;
            fimDeJogo = j.getNome() + " encontrou a fonte de infecção.";
        } else {
            interfaceJogo.imprimeCabecalho();
            interfaceJogo.imprimeTabuleiro(tabuleiro, jogadores);
        }
        return setordestino;
    }
}