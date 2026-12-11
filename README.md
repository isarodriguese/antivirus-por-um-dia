# Antivírus por um dia

Jogo de estratégia por turnos no terminal, feito em Java para a disciplina de Paradigmas de Programação (UFPR, 2026/2).

Dois jogadores começam no centro de um tabuleiro de setores infectados e têm 25 ciclos para encontrar a fonte da infecção.
A cada turno, cada jogador pode se mover, procurar no setor ou atacar os vírus que encontrar, e no fim do ciclo os vírus contra-atacam.

- **P1 (Jogador Simples):** se ele for eliminado, o jogo acaba
- **P2 (Jogador Suporte):** tem a habilidade especial de recuperar a defesa, a própria ou a do P1
- Setores normais, ocultos e privados, cada um com regras diferentes

## Como rodar

```bash
make rodar
```

## Estrutura

O projeto usa orientação a objetos com herança e polimorfismo:

- `Personagem` -> `Jogador` (`JogadorSimples`, `JogadorSuporte`) e `Inimigo`
- `Setor` -> `SetorNormal`, `SetorOculto`, `SetorPrivado`
- `InterfaceJogo` / `InterfaceTerminal`: separação entre a lógica do jogo e a exibição

## Autoras

- Isadora Rodrigues Espinha
- [Isabella Stuart](https://github.com/isabellasstuart)
- [Julia Acras](https://github.com/julia-acras)
- [Maria Eduarda Prada](https://github.com/mariapradas)