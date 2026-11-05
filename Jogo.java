import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class Jogo{
    int maximoCiclos = 25;
    private ArrayList<Jogador> jogadores; //lista de jogadores - array?
    private Tabuleiro tabuleiro;
    private int cicloAtual; //ciclo atual
    private boolean modoJogo; //saber se o jogo esta acontecendo - falso quando jogo acabou
    private boolean vitoria;
    private String fimdeJogo; //imprimir o pq o jogo acabou
    private Scanner teclado; //entrada do teclado;

    private Random aleatorio = new Random();  //?

    //construtor jogo:
    public Jogo(){
        tabuleiro = new Tabuleiro(); 

        Jogador p1 = new JogadorSimples(); 
        Jogador p2 = new JogadorSuporte(p1); 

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

    public void iniciarJogo(){
        System.out.println("Jogo Iniciado");
        while(modoJogo){
            cicloAtual = cicloAtual + 1;
            System.out.println("----Ciclo: " + cicloAtual + "/25----");
            for(Jogador j : jogadores){
                if (j.estaVivo() && modoJogo) 
                    turnoJogador(j);
            }
            if(modoJogo)
                turnoInimigos();

            verificaFimCiclo();
        }

        exibeResultado();
    }

    public void verificaFimCiclo(){
        if(!modoJogo)
            return;

        if(jogadoresMortos()){
            modoJogo = false;
            fimdeJogo = "jogadores eliminados.";
        }
        else if(cicloAtual >= maximoCiclos){
            modoJogo = false;
            fimdeJogo = "limite de ciclos atingidos.";
        }
    }

    private boolean jogadoresMortos(){
        for(Jogador j : jogadores){
            if(j.estaVivo()) 
                return false;
        }

        return true;
    }

    private void exibeResultado(){
        System.out.println("----FIM DE JOGO----");
        System.out.println("Motivo: " + fimdeJogo);
        if(vitoria)
            System.out.println("Parabéns!!");
        else
            System.out.println("Derrota...");
        
        teclado.close();
    }

    private void turnoJogador(Jogador j){
        Setor setor = tabuleiro.getSetor(j.getX(), j.getY()); 

        System.out.println("\nVez do jogador: " + j.getNome() + " | ATK " + j.getAtk() + " | DEF " + j.getDef()); 
        if(setor.Inimigos())
            turnoDefesa(j, setor);
        else
            turnoLivre(j, setor);
    }

    //fazer depois
    private void turnoDefesa(Jogador j, Setor setor){
        for(int acao = 1; acao <= 2; acao++){
            if(!setor.Inimigos()){ //metodo saber se o setor tem inimigos duda
                System.out.println("Setor sem inimigos.");
                return;
            }

            System.out.println("ação " + acao + "/2 do jogador " + j.getNome());
            System.out.println("1 - Atacar\n2 - Procurar");
            int opcaoMaxAcao = 2;

            if (j.temHabilidadeEspecial() && acao == 1){ 
                System.out.println("3 - Recuperar defesa");
                opcaoMaxAcao = 3;
            }     

            System.out.println("Digite a opção: ");
            int opcaoAcao = teclado.nextInt();
            while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao){
                System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
                opcaoAcao = teclado.nextInt();
            }

            switch(opcaoAcao){
                case 1:
                    j.atacar(j, setor); //passar virus alvo?????!!!!
                    break;
                case 2:
                    j.procurar(setor); 
                    break;
                case 3:
                    j.ganharDef(j); //aqui preciso passar como parametro um numero aleatorio?, preciso mexer no jogador tb
                    return;                
            }
        }

    }

    private void turnoLivre(Jogador j, Setor setor){
        System.out.println("1 - Mover\n2 - Procurar");
        int opcaoMaxAcao = 2;

        if (j.temHabilidadeEspecial()){ 
            System.out.println("3 - Recuperar defesa");
            opcaoMaxAcao = 3;
        }   

        System.out.println("Digite a opção: ");
        int opcaoAcao = teclado.nextInt();
        while(opcaoAcao < 1 || opcaoAcao > opcaoMaxAcao){
            System.out.println("Opção inválida, escolha entre 1 e " + opcaoMaxAcao + ": ");
            opcaoAcao = teclado.nextInt();
        }

        switch(opcaoAcao){
            case 1:
                j.movimentar(j, setor); //passar novas coordenadas como parametro
                break;
            case 2:
                j.procurar(setor);
                break;
            case 3:
                j.ganharDef(j); //aqui preciso passar como parametro um numero aleatorio?, preciso mexer no jogador tb
                return;                
        }
    }
}