import java.util.ArrayList;
import java.util.List;

public class InterfaceTerminal implements InterfaceJogo {

    public void imprimeCabecalho() {
        System.out.println("-----------------------------");
        System.out.println("|   Antivírus por um dia    |");
        System.out.println("-----------------------------");
    }

    /* Desenha a borda superior de cada setor da linha x;
       Mostra uma porta caso o setor tiver portas visíveis (norte e sul).*/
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

    /*Desenha o conteúdo cada setor da linha x;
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

    //Imprime linhas dos setores: para somente um setor se estiverem juntos, e dois se não estiverem
    private void imprimeSetoresLaterais(Setor setorJ1, Setor setorJ2, boolean juntos, int linhaSetor) {
        System.out.print("   ");
        imprimeLinhaSetor(setorJ1, linhaSetor);
        if (!juntos) {
            imprimeLinhaSetor(setorJ2, linhaSetor);
        }
        System.out.println();
    }

    //Desenha o tabuleiro e o setor dos jogadores.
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
            case 0:     //titulo com as coordenadas do setor
                System.out.print("     Setor [" + s.getX() + "," + s.getY() + "]  ");
                break;

            case 1:     //espaçamento
                break;

            case 2:     //borda superior do setor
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

            case 4:     //parte interna do setor vazia
                System.out.print("   |             |");
                break;

            case 5:     //paredes lateriais
                String portaOeste = s.temPorta(Direcao.OESTE) ? "*" : "|";
                String portaLeste = s.temPorta(Direcao.LESTE) ? "*" : "|";
                System.out.print("   " + portaOeste + "             " + portaLeste);
                break;

            case 6:     //nome dos jogadores presentes no setor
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

            case 8:     //borda inferior do painel
                if (s.temPorta(Direcao.SUL)) {
                    System.out.print("   |------*------|");
                } else {
                    System.out.print("   |-------------|");
                }
                break;
        }
    }

    public void imprimeCicloTurno(int tipo, int cicloAtual, int maxCiclos, Jogador j) {
        switch (tipo) {
            case 1:
                imprimeCiclo(cicloAtual, maxCiclos);
                break;
            case 2:
                imprimeVezJogador(j);
                break;
            case 3:
                imprimeQuebraLinha();
                break;
            case 4:
                imprimeTurnoInimigos();
                break;
        }
    }

    private void imprimeCiclo(int cicloAtual, int maxCiclos) {
        System.out.println();
        System.out.println("------------Ciclo: " + cicloAtual + "/" + maxCiclos + "------------");
    }

    private void imprimeVezJogador(Jogador j) {
        System.out.println("\nVez do jogador: " + j.getNome());
    }

    private void imprimeQuebraLinha() {
        System.out.println();
    }

    private void imprimeTurnoInimigos() {
        System.out.println("\n---- Turno dos Inimigos ----");
    }

    public void imprimeMenuAcao(boolean temInimigos, Jogador j, Setor setor, int acao) {
        if (temInimigos) {
            imprimeMenuNovoSetor(j, setor, acao);
        } else {
            imprimeMenuSetorVisitado(j, setor, acao);
        }
    }

    private void imprimeMenuSetorVisitado(Jogador j, Setor setor, int acao) {
        System.out.println("\n----Ação " + acao + "/2 do jogador " + j.getNome() + "----");
        System.out.println("Setor [" + setor.getX() + "," + setor.getY() + "] - Tipo: " + setor.getTipo());
        imprimeOpcaoProcurar(1, setor);
        System.out.println("2 - Mover");
        if (j.temHabilidadeEspecial() && acao == 1) {
            System.out.println("3 - Recuperar defesa");
        }
    }

    private void imprimeMenuNovoSetor(Jogador j, Setor setor, int acao) {
        System.out.println("\n----Ação " + acao + "/2 do jogador " + j.getNome() + "----");
        System.out.println("Setor [" + setor.getX() + "," + setor.getY() + "] - Tipo: " + setor.getTipo());
        System.out.println("1 - Atacar");
        imprimeOpcaoProcurar(2, setor);
        if (j.temHabilidadeEspecial() && acao == 1) {
            System.out.println("3 - Recuperar defesa");
        }
    }

    private void imprimeOpcaoProcurar(int numero, Setor setor) {
        if (setor.podeProcurar())
            System.out.println(numero + " - Procurar");
        else
            System.out.println(numero + " - Procurar (indisponivel em setor privado)");
    }

    public void imprimeCombate(int tipo, Jogador alvoJogador, Inimigo alvoInimigo, int indiceVirus, int defAntes, boolean acertou) {
        switch (tipo) {
            case 1:
                imprimeAtaqueJogador(acertou, alvoInimigo, indiceVirus);
                break;
            case 2:
                imprimeAtaqueInimigo(alvoJogador, alvoInimigo, indiceVirus, defAntes);
                break;
            case 3:
                imprimeJogadorEliminado(alvoJogador);
                break;
            case 4:
                imprimeSemAtaquesInimigos();
                break;
        }
    }

    private void imprimeAtaqueJogador(boolean acertou, Inimigo alvo, int indiceVirus) {
        if (acertou) {
            if (alvo.estaVivo()) {
                System.out.println("Vírus " + indiceVirus + " atingido! DEF do vírus: " + alvo.getDef());
            } else {
                System.out.println("Vírus " + indiceVirus + " atingido! DEF do vírus: 0 (Vírus eliminado!)");
            }
        } else {
            System.out.println("O ataque contra o Vírus " + indiceVirus + " falhou.");
        }
    }

    private void imprimeAtaqueInimigo(Jogador alvo, Inimigo virus, int indiceVirus, int defAntes) {
        String prefixoVirus = "Vírus " + indiceVirus + " (Setor [" + virus.getX() + "," + virus.getY() + "])";
        if (alvo.getDef() < defAntes)
            System.out.println(prefixoVirus + " atacou " + alvo.getNome() + "! DEF: " + defAntes + " -> " + Math.max(0, alvo.getDef()));
        else
            System.out.println(prefixoVirus + " errou o ataque em " + alvo.getNome() + ".");
    }

    private void imprimeJogadorEliminado(Jogador alvo) {
        System.out.println("Jogador " + alvo.getNome() + " eliminado.");
    }

    private void imprimeSemAtaquesInimigos() {
        System.out.println("Nenhum vírus atacou neste ciclo.");
    }

    public void imprimeAcoes(int tipo, Jogador j, Jogador p1, Setor setor, int numeroDado, int inimigosEliminados) {
        switch (tipo) {
            case 1:
                imprimePromptRolarDado();
                break;
            case 2:
                imprimeResultadoProcurar(j, numeroDado, inimigosEliminados);
                break;
            case 3:
                imprimeMenuRecuperarDefesa(j, p1);
                break;
            case 4:
                imprimeDefesaRecuperada(j);
                break;
            case 5:
                imprimeMenuDirecoes(setor);
                break;
            case 6:
                imprimeFonteEncontrada();
                break;
            case 7:
                imprimeMovimentoSetor(j, setor);
                break;
        }
    }

    private void imprimePromptRolarDado() {
        System.out.println("Digite Enter para rolar o dado!");
    }

    private void imprimeResultadoProcurar(Jogador j, int numero, int inimigosEliminados) {
        System.out.print("Você tirou " + numero + " e ");
        switch (numero) {
            case 4:
                System.out.println("ganhou 1 de DEF! (DEF atual de " + j.getNome() + ": " + j.getDef() + ")");
                break;
            case 5:
                System.out.println("ganhou 2 de DEF! (DEF atual de " + j.getNome() + ": " + j.getDef() + ")");
                break;
            case 6:
                System.out.println("fez todos os inimigos perderem 1 de DEF!");
                if (inimigosEliminados > 0) {
                    System.out.println(inimigosEliminados + " vírus eliminado(s) no setor!");
                }
                break;
            default:
                System.out.println("não ganhou nada.");
                break;
        }
    }

    private void imprimeMenuRecuperarDefesa(Jogador j, Jogador p1) {
        System.out.println("Recuperar defesa de: ");
        System.out.println("1 - P2 (Você)");
        if (p1.estaVivo() && j.estaoJuntos(p1))
            System.out.println("2 - P1");
        else
            System.out.println("2 - Opção indisponível (P1 não está neste setor)");
    }

    private void imprimeDefesaRecuperada(Jogador alvo) {
        System.out.println("Defesa de " + alvo.getNome() + " recuperada! (DEF atual: " + alvo.getDef() + ")");
    }

    private void imprimeMenuDirecoes(Setor setorOrigem) {
        System.out.println("Direções:");
        for (int d = 0; d < Direcao.TOTAL; d++)
            if (setorOrigem.temPorta(d))
                System.out.println(d + 1 + " - " + Direcao.getNome(d));
    }

    private void imprimeFonteEncontrada() {
        System.out.println("Você encontrou a fonte de infecção");
    }

    private void imprimeMovimentoSetor(Jogador j, Setor setorDestino) {
        System.out.println(j.getNome() + " moveu-se para o Setor [" + setorDestino.getX() + "," + setorDestino.getY() + "] (Tipo: " + setorDestino.getTipo() + ").");
        List<Inimigo> inimigos = setorDestino.getInimigos();
        if (!inimigos.isEmpty()) {
            System.out.print("Atenção! Há " + inimigos.size() + " vírus neste setor: ");
            for (int i = 0; i < inimigos.size(); i++) {
                Inimigo inim = inimigos.get(i);
                System.out.print("Vírus " + (i + 1) + " (" + inim.getAtk() + "/" + inim.getDef() + ")");
                if (i < inimigos.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Nenhum vírus neste setor.");
        }
    }

    public void imprimeEntradaValidacao(int tipo, int opcaoMax) {
        switch (tipo) {
            case 1:
                imprimeSolicitacaoOpcao();
                break;
            case 2:
                imprimeErroSetorPrivado();
                break;
            case 3:
                imprimeErroOpcaoInvalida(opcaoMax);
                break;
            case 4:
                imprimeErroRecuperarDefesaP1();
                break;
            case 5:
                imprimeErroSemPorta();
                break;
            case 6:
                imprimeErroMovimento();
                break;
            case 7:
                imprimeErroEntradaNaoNumerica();
                break;
        }
    }

    private void imprimeSolicitacaoOpcao() {
        System.out.println("Digite a opção: ");
    }

    private void imprimeErroSetorPrivado() {
        System.out.println("Não é possível procurar em setor privado. Escolha outra opção.");
    }

    private void imprimeErroOpcaoInvalida(int opcaoMax) {
        System.out.println("Opção inválida, escolha entre 1 e " + opcaoMax + ": ");
    }

    private void imprimeErroRecuperarDefesaP1() {
        System.out.println("Não é possível recuperar a defesa de P1 neste momento. Escolha outra opção: ");
    }

    private void imprimeErroSemPorta() {
        System.out.println("Não há portas nessa direção.");
    }

    private void imprimeErroMovimento() {
        System.out.println("Não foi possível mover.");
    }

    private void imprimeErroEntradaNaoNumerica() {
        System.out.println("Digite apenas números: ");
    }

    public void imprimeResultado(boolean vitoria, String fimDeJogo) {
        System.out.println("----FIM DE JOGO----");
        System.out.println("Motivo: " + fimDeJogo);
        if (vitoria)
            System.out.println("Parabéns!!");
        else
            System.out.println("Derrota...");
    }
}