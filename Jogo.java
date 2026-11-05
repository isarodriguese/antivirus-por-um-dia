import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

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

        System.out.println("\nVez do jogador: " + j.getNome() + " | ATK " + j.getAtk() + " | DEF " + j.getDef()); 
        if(setor.Inimigos() && !setor.foiVisitado())
            turnoDefesa(j, setor);
        else if(!setor.Inimigos() && !setor.foiVisitado())
            turnoLivre(j, setor);
        else
            turnoSetorVisitado(j, setor);
    }

    private void turnoSetorVisitado(Jogador j, Setor setor){
        System.out.println("1 - Procurar");
        int opcaoMaxAcao = 1;

        if (j.temHabilidadeEspecial()){ 
            System.out.println("2 - Recuperar defesa");
            opcaoMaxAcao = 2;
        }

        System.out.println("Digite a opção: ");
        int opcaoAcao = teclado.nextInt();
        while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao) {
            System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
            opcaoAcao = teclado.nextInt();
        }

        switch(opcaoAcao) {
            case 1:
                j.procurar(setor);
                break;
            case 2:
                recuperarDefesa(j);
                break;               
        }
    }

    private void turnoDefesa(Jogador j, Setor setor) {
        for(int acao = 1; acao <= 2; acao++){
            if(!setor.Inimigos()){ 
                System.out.println("Setor sem inimigos.");
                return;
            }

            System.out.println("ação " + acao + "/2 do jogador " + j.getNome());
            System.out.println("1 - Atacar\n2 - Procurar");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1) { 
                System.out.println("3 - Recuperar defesa");
                opcaoMaxAcao = 3;
            }    

            System.out.println("Digite a opção: ");
            int opcaoAcao = teclado.nextInt();
            while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao) {
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
                opcaoAcao = teclado.nextInt();
            }

            switch(opcaoAcao) {
                case 1:
                    atacarVirus(j, setor);
                    break;
                case 2:
                    j.procurar(setor); 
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
                for(Inimigo virus : setor.getInimigos()){
                    for(Jogador alvo : alvos){
                        houveAtaque = true;
                        int defAntes = alvo.getDef();
                        virus.atacar(alvo);

                        if(alvo.getDef() < defAntes)
                            System.out.println("Vírus atacou! DEF antes: " + defAntes + "DEF agora: " + alvo.getDef());
                        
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
        Inimigo alvo = inimigos.get(inimigos.size() - 1);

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

    private void turnoLivre(Jogador j, Setor setor) {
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

        switch(opcaoAcao) {
            case 1:
                moverJogador(j, setor);
                break;
            case 2:
                j.procurar(setor);
                break;
            case 3:
                recuperarDefesa(j);
                return;                
        }
    }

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

    private void moverJogador(Jogador j, Setor setororigem){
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
            return;
        }

        System.out.println(j.getNome() + " foi para o setor [" + setordestino.getX() + "," + setordestino.getY() + "]");

        if(tabuleiro.ehFonte(setordestino)){
            System.out.println("Você encontrou a fonte de infecção");
            vitoria = true;
            modoJogo = false;
            fimDeJogo = j.getNome() + " encontrou a fonte de infecção.";
        }
    }
}