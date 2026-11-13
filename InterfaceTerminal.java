import java.util.ArrayList;
import java.util.List;

public class InterfaceTerminal implements InterfaceJogo {

    public void imprimeCabecalho() {
        System.out.println("-----------------------------");
        System.out.println("|   Antivírus por um dia    |");
        System.out.println("-----------------------------");
    }

    /*Método auxiliar: desenha a borda superior de cada setor da linha x;
    Mostra uma porta caso o setor tiver portas visíveiss a norte ou sul.*/
    private void imprimeBordasSuperiores(int x, Tabuleiro tabuleiro) {
        System.out.print("    |");
        for (int y = 1; y <= Tabuleiro.TAMANHO; y++) {
            Setor s = tabuleiro.getSetor(x, y);
            Setor vizinhoNorte = tabuleiro.getSetor(x + Direcao.getDx(Direcao.NORTE),
                                                    y + Direcao.getDy(Direcao.NORTE));

            if (s.portaVisivel(Direcao.NORTE) || 
               (vizinhoNorte != null && vizinhoNorte.portaVisivel(Direcao.SUL))) {
                System.out.print("-*-|");
            } else {
                System.out.print("---|");
            }
        }
    }

    /*Método auxiliar: desenha o conteúdo cada setor da linha x;
    Mostra portas caso sejam visiveis a leste.*/
    private void imprimeConteudoInterno(int x, Tabuleiro tabuleiro) {
        System.out.print(x + "   |");
        for (int y = 1; y <= Tabuleiro.TAMANHO; y++) {
            Setor s = tabuleiro.getSetor(x, y);

            if (x == Tabuleiro.CENTRO && y == Tabuleiro.CENTRO) {
                System.out.print(" C ");
            } else if (s.temJogadores()) {
                List<Jogador> presentes = s.getJogadores();
                if (presentes.size() > 1) {
                    System.out.print(" P ");
                } else {
                    System.out.print(presentes.get(0).getNome() + " ");
                }
            } else if (tabuleiro.ehFonte(s)) {
                System.out.print(" X ");
            } else {
                System.out.print("   ");
            }

            Setor vizinhoLeste = tabuleiro.getSetor(
                x + Direcao.getDx(Direcao.LESTE),
                y + Direcao.getDy(Direcao.LESTE)
            );

            if (s.portaVisivel(Direcao.LESTE) || (vizinhoLeste != null && vizinhoLeste.portaVisivel(Direcao.OESTE))) {
                System.out.print("*");
            } else {
                System.out.print("|");
            }
        }
    }

    //Imprime paineis laterais: um se os jogadores estõ juntos, dois se estão separados.
    private void imprimeSetoresLaterais(Setor setorJ1, Setor setorJ2, boolean juntos, int linhaSetor) {
        System.out.print("   ");
        imprimeLinhaSetor(setorJ1, linhaSetor);
        if (!juntos) {
            imprimeLinhaSetor(setorJ2, linhaSetor);
        }
        System.out.println();
    }

    //Desenha o tabuleiro e, ao lado, o painel do setor dos jogadores.
    public void imprimeTabuleiro(Tabuleiro tabuleiro, ArrayList<Jogador> jogadores) {
        Jogador j1 = jogadores.get(0);
        Jogador j2 = jogadores.get(1);
        Setor setorJ1 = tabuleiro.getSetor(j1.getX(), j1.getY());
        Setor setorJ2 = tabuleiro.getSetor(j2.getX(), j2.getY());
        boolean juntos = j1.estaoJuntos(j2);
        int linhaSetor = 0; // para usar em imprimeLinhaSetor

        System.out.print("      ");
        System.out.println("1   2   3   4   5");

        for (int x = 1; x <= Tabuleiro.TAMANHO; x++) {
            imprimeBordasSuperiores(x, tabuleiro);
            if (x > 1) {
                imprimeSetoresLaterais(setorJ1, setorJ2, juntos, linhaSetor);
                linhaSetor++;
            } else {
                System.out.println();
            }

            // gerencia conteúdo interno dos setores e paredes/portas verticais
            imprimeConteudoInterno(x, tabuleiro);
            imprimeSetoresLaterais(setorJ1, setorJ2, juntos, linhaSetor);
            linhaSetor++;
        }

        // borda inferior do tabuleiro
        System.out.println("    |---|---|---|---|---|");
    }

    public void imprimeLinhaSetor(Setor s, int linha) {
        switch (linha) {
            case 0:     //titulo com as coordenadas do setor;
                System.out.print("     Setor [" + s.getX() + "," + s.getY() + "]  ");
                break;

            case 1:     //linha de espaçmento;
                break;

            case 2:     //borda superior do painel;
                if (s.temPorta(Direcao.NORTE)) {
                    System.out.print("   |------*------|");
                } else {
                    System.out.print("   |-------------|");
                }
                break;

            case 3:     //até 3 inimigos no formato atk/def
                List<Inimigo> inimigos = s.getInimigos();
                System.out.print("   | ");
                for (int i = 0; i < 3; i++) {
                    if (i < inimigos.size()) {
                        Inimigo inim = inimigos.get(i);
                        System.out.print(inim.getAtk() + "/" + inim.getDef() + " ");
                    } else {
                        System.out.print("    ");
                    }
                }
                System.out.print("|");
                break;

            case 4:     //linha interna vazia
                System.out.print("   |             |");
                break;

            case 5:     //paredes lateriais;
                String portaOeste = s.temPorta(Direcao.OESTE) ? "*" : "|";
                String portaLeste = s.temPorta(Direcao.LESTE) ? "*" : "|";
                System.out.print("   " + portaOeste + "             " + portaLeste);
                break;

            case 6:     //nome os jogadores presentes no setor
                List<Jogador> jogadoresNome = s.getJogadores();
                if (jogadoresNome.size() == 2) {
                    Jogador p1 = jogadoresNome.get(0);
                    Jogador p2 = jogadoresNome.get(1);
                    System.out.print("   |  " + p1.getNome() + "     " + p2.getNome() + "  |");
                } else if (jogadoresNome.size() == 1) {
                    Jogador p = jogadoresNome.get(0);
                    System.out.print("   |  " + p.getNome() + "         |");
                } else {
                    System.out.print("   |             |");
                }
                break;

            case 7:     //atk/def dos jogadores;
                List<Jogador> jogadoresStats = s.getJogadores();
                if (jogadoresStats.size() == 2) {
                    Jogador p1 = jogadoresStats.get(0);
                    Jogador p2 = jogadoresStats.get(1);
                    String status1 = p1.getAtk() + "/" + p1.getDef();
                    String status2 = p2.getAtk() + "/" + p2.getDef();
                    System.out.printf("   |  %-6s%-5s|", status1, status2);
                } else if (jogadoresStats.size() == 1) {
                    Jogador p = jogadoresStats.get(0);
                    String status = p.getAtk() + "/" + p.getDef();
                    System.out.printf("   |  %-11s|", status);
                } else {
                    System.out.print("   |             |");
                }
                break;

            case 8:     //borda inferior do painel;
                if (s.temPorta(Direcao.SUL)) {
                    System.out.print("   |------*------|");
                } else {
                    System.out.print("   |-------------|");
                }
                break;
        }
    }

    public void imprimeAtualizacoes() {
    }

    public void imprimeResultado() {
    }
}