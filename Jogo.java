import java.util.Scanner;
import java.util.ArrayList;

public class Jogo{
    int maximoCiclos = 25;
    private ArrayList<Jogador> jogadores; //lista de jogadores - array?
    private Tabuleiro tabuleiro;
    private int cicloAtual; //ciclo atual
    private boolean modoJogo; //saber se o jogo esta acontecendo - falso quando jogo acabou
    private Jogador winner;
    private String fimdeJogo; //imprimir o pq o jogo acabou
    private Scanner teclado; //entrada do teclado;

    //construtor jogo:
    public Jogo(){
        tabuleiro = new Tabuleiro(); //metodo criar tabuleiro duda

        jogadores = new ArrayList<>();

        Jogador p1 = new JogadorSimples; //metodo isadora 
        Jogador p2 = new JogadorSuporte; //metodo isadora

        //adcionar jogadores na lista!!
        jogadores.add(p1);
        jogadores.add(p2);

        cicloAtual = 0;
        modoJogo = true;
        winner = null; //?
        teclado = new Scanner(System.in);
    }

    public void IniciarJogo(){
        System.out.println("Jogo Iniciado");
        while(modoJogo){
            cicloAtual = cicloAtual + 1;
            System.out.println("Ciclo: " + cicloAtual + "/25");
            for(Jogador j : jogadores){
                if (j.Vivo() && modoJogo) //metodo p saber se jogador ta vivo isadora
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
            if(j.Vivo()) //metodo p saber se jogador ta vivo isadora
                return false;
        }

        return true;
    }

    private void turnoJogador(Jogador j){

        //metodo p pegar o setor duda
        Setor setor = tabuleiro.getSetor(j.getX(), j.getY()); //metodos p pegar coordenadas dos jogadores isadora

        System.out.println("vez do jogador: " + j.getNome()); //metodo pegar nome jogador isadora
        if(setor.Inimigos())
            Defesa(j, setor);
        else
            Livre(j, setor);
    }

    private void Defesa(Jogador j, Setor setor){
        for(int acao = 1; acao <= 2; acao++){
            if(!setor.Inimigos()){ //metodo saber se o setor tem inimigos duda
                System.out.println("setor sem inimigos.");
                return;
            }

            System.out.println("ação " + acao + "/2 do jogador " + j.getNome()); //metodo pegar nome jogador isadora
            System.out.println("1 - Atacar\n2 - Procurar");
            int opcaoMaxAcao = 2;

            if (j.HabilidadeEspecial() && acao == 1){ //metodo saber se jogador tem hab especial isadora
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
                    acaoAtacar(j, setor); //metodo isadora
                    break;
                case 2:
                    acaoProcurar(j, setor); //metodo isadora
                    break;
                case 3:
                    acaoRecuperarDefesa(j); //metodo isadora
                    return;                
            }
        }

    }

    private void Livre(Jogador j, Setor setor){
        System.out.println("1 - Mover\n2 - Procurar");
        int opcaoMaxAcao = 2;

        if (j.HabilidadeEspecial()){ //metodo saber se jogador tem hab especial isadora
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
                acaoMover(j, setor); //metodo isadora
                break;
            case 2:
                acaoProcurar(j, setor); //metodo isadora
                break;
            case 3:
                acaoRecuperarDefesa(j); //metodo isadora
                return;                
        }
    }
}