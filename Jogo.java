import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogo {
	// Atributos
    private static final int MAX_CICLOS = 25;
    private ArrayList<Jogador> jogadores; 
    private Tabuleiro tabuleiro;
    private int cicloAtual; 
    private boolean modoJogo;
    private boolean vitoria;
    private String fimDeJogo;
    private Scanner teclado;
	private Random aleatorio = new Random();

    // Construtor
    public Jogo() {
        tabuleiro = new Tabuleiro(); 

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
        System.out.println("Jogo Iniciado");
        while(modoJogo){
            cicloAtual = cicloAtual + 1;
            System.out.println("------------Ciclo: " + cicloAtual + "/" + MAX_CICLOS + "------------");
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

        System.out.println("\n------------Vez do jogador: " + j.getNome() + " (ATK " + j.getAtk() + " | DEF " + j.getDef() + ") ------"); 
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
            System.out.println("\n----Ação " + acao + "/" + 2 +  "do jogador " + j.getNome() + "----");
            exibeProcurar(1, setor);
            System.out.println("2 - Mover");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1){ 
                System.out.println("3 - Recuperar defesa");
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
                        System.out.println("Há " + setor.getInimigos().size() + " vírus neste setor");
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
                System.out.println("Setor sem inimigos.");
                exibeProcurar(1, setor);
                System.out.println("2 - Mover");
                int opcao = lerOpcao(2, 1, setor);
				acao = acao + 1; 
                if(opcao == 1)
                    procurarNoSetor(j, setor);
                else {
                    setor = moverJogador(j, setor);
					if(!modoJogo) return;
				}
                continue;
            }

            System.out.println("\n----Ação " + acao + "/" + acoes +  "do jogador " + j.getNome() + "----");
            System.out.println("1 - Atacar");
            exibeProcurar(2, setor);
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1 && acoes == 2) { 
                System.out.println("3 - Recuperar defesa");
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

        for(int x = 1; x <= Tabuleiro.TAMANHO; x++){
            for(int y = 1; y <= Tabuleiro.TAMANHO; y++){
                Setor setor = tabuleiro.getSetor(x,y);

                List<Jogador> alvos = jogadoresVivos(setor);
                List<Inimigo> inimigos = setor.getInimigos();
                for(int i = 0; i < inimigos.size(); i++){
                    System.out.println("quantidade de virus no setor: " + inimigos.size());
                    Inimigo virus = inimigos.get(i);
                    System.out.println("Vírus " + (i + 1) + " -> ATK: " + virus.getAtk() + " | DEF: " + virus.getDef());
                    for(Jogador alvo : alvos){
						if(!alvo.estaVivo()) continue; //verifica se jogador está vivo, se não estiver não ataca
                        houveAtaque = true;
                        int defAntes = alvo.getDef();
                        virus.atacar(alvo);

                        if(alvo.getDef() < defAntes)
                            System.out.println("Vírus atacou! DEF antes: " + defAntes + "DEF agora: " + alvo.getDef() + "virus atacou jogador " + alvo.getNome());
                        
                        if(!alvo.estaVivo())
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

        //linha para teste  
        System.out.println("DEF atual do inimigo: " + alvo.getDef());

        if(setor.ataqueAcerta()) {
            j.atacar(alvo);
            System.out.println("Alvo atingido! DEF do vírus: " + alvo.getDef());
        }
        else
            System.out.println("O ataque falhou.");
        
        setor.removerMortos();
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

   private void exibeProcurar(int numero, Setor setor){
        if(setor.podeProcurar())
            System.out.println(numero + " - Procurar");
        else
            System.out.println(numero + " - Procurar (indisponivel em setor privado)");

    }

    private int lerOpcao(int opcaoMax, int opcaoProcurar, Setor setor){
        System.out.println("Digite a opção: ");
        int opcao = teclado.nextInt();
        while(opcao < 1 || opcao > opcaoMax || (opcao == opcaoProcurar && !setor.podeProcurar())){
            if(opcao == opcaoProcurar && !setor.podeProcurar())
                System.out.println("Não é possível procurar em setor privado. Escolha outra opção.");
            else
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMax + ": ");
            opcao = teclado.nextInt();
        }
        return opcao;
    }

    private void recuperarDefesa(Jogador j) {
        JogadorSuporte suporte = (JogadorSuporte) j;
        Jogador p1 = jogadores.get(0);
        
        System.out.println("Recuperar defesa de: ");
        System.out.println("1 - P2 (Você)");
        if(p1.estaVivo() && j.estaoJuntos(p1))
            System.out.println("2 - P1");
        else
            System.out.println("2 - Opção indisponível (P1 não está neste setor)");

        System.out.println("Digite a opção: ");
        int opcaoDef = teclado.nextInt();
        while(opcaoDef < 1 || opcaoDef > 2 || (opcaoDef == 2 && !(p1.estaVivo() && j.estaoJuntos(p1)))){
            if(opcaoDef == 2 && !(p1.estaVivo() && j.estaoJuntos(p1)))
                System.out.println("Não é possível recuperar a defesa de P1 neste momento. Escolha outra opção: ");
            else
                System.out.println("Opção inválida, escolha entre 1 e 2: ");
            opcaoDef = teclado.nextInt();
        }
        Jogador alvo;
        if(opcaoDef == 1)
            alvo = j;
        else
            alvo = p1;
        if(suporte.recuperarDef(alvo))
            System.out.println("Jogador com defesa recuperaada!");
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

        System.out.println(j.getNome() + " foi para o setor [" + setordestino.getX() + "," + setordestino.getY() + "]");

        if(tabuleiro.ehFonte(setordestino)){
            System.out.println("Você encontrou a fonte de infecção");
            vitoria = true;
            modoJogo = false;
            fimDeJogo = j.getNome() + " encontrou a fonte de infecção.";
        }
        return setordestino;
    }
}