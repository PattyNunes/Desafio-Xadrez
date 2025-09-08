import java.util.List;
import java.util.Scanner;

// Loop principal do jogo no console
public class BatalhaNaval {
    private Jogador jogador1;
    private Jogador jogador2;
    private Jogador jogadorAtual;
    private final Scanner scanner = new Scanner(System.in);
    private boolean jogoAtivo;

    public BatalhaNaval() {
        inicializarJogo();
    }

    // ===== Utilidades de entrada robusta =====
    // Lê um inteiro no intervalo [min, max], consumindo o Enter remanescente
    private int lerInteiro(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                scanner.nextLine(); // consome o Enter e evita "pulo" do nextLine
                if (v >= min && v <= max) return v;
                System.out.printf("Valor fora do intervalo (%d a %d). Tente novamente.%n", min, max);
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.nextLine(); // descarta token inválido
            }
        }
    }

    // Lê duas coordenadas em uma linha: "x y", validando 0..9
    private int[] lerCoordenadas(String rotulo) {
        while (true) {
            System.out.printf("%s Digite linha e coluna (0-9 0-9): ", rotulo);
            String linha = scanner.nextLine().trim();
            String[] partes = linha.split("\\s+");
            if (partes.length == 2) {
                try {
                    int x = Integer.parseInt(partes[0]);
                    int y = Integer.parseInt(partes[1]);
                    if (x >= 0 && x <= 9 && y >= 0 && y <= 9) {
                        return new int[]{x, y};
                    }
                } catch (NumberFormatException ignore) {}
            }
            System.out.println("Coordenadas inválidas. Exemplo válido: 3 5");
        }
    }
    // ========================================

    private void inicializarJogo() {
        System.out.println("=== Batalha Naval com Habilidades Especiais ===");

        System.out.print("Nome do Jogador 1: ");
        String nome1 = scanner.nextLine();
        if (nome1.isEmpty()) nome1 = "Jogador 1";
        jogador1 = new Jogador(nome1);

        System.out.print("Nome do Jogador 2: ");
        String nome2 = scanner.nextLine();
        if (nome2.isEmpty()) nome2 = "Jogador 2";
        jogador2 = new Jogador(nome2);

        posicionarNavios(jogador1);
        posicionarNavios(jogador2);

        jogadorAtual = jogador1;
        jogoAtivo = true;
    }

    private void posicionarNavios(Jogador jogador) {
        System.out.println("\n" + jogador.getNome() + ", posicione seus navios:");
        int[] tamanhosNavios = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

        for (int i = 0; i < tamanhosNavios.length; i++) {
            boolean posicionado = false;
            while (!posicionado) {
                System.out.printf("Navio %d (tamanho %d)%n", i + 1, tamanhosNavios[i]);

                int[] xy = lerCoordenadas("Posição inicial:");
                int x = xy[0];
                int y = xy[1];
                int direcao = lerInteiro("Direção (0=horizontal, 1=vertical): ", 0, 1);

                if (posicionarNavio(jogador.getTabuleiro(), x, y, tamanhosNavios[i], direcao)) {
                    posicionado = true;
                    System.out.println("Navio posicionado com sucesso!");
                } else {
                    System.out.println("Posição inválida! Tente novamente.");
                }
            }
        }
    }

    private boolean posicionarNavio(Tabuleiro tabuleiro, int x, int y, int tamanho, int direcao) {
        // Verifica faixa e colisão
        for (int i = 0; i < tamanho; i++) {
            int novoX = x + (direcao == 1 ? i : 0);
            int novoY = y + (direcao == 0 ? i : 0);

            if (!tabuleiro.posicaoValida(novoX, novoY) ||
                tabuleiro.getEstado(novoX, novoY) != Tabuleiro.AGUA) {
                return false;
            }
        }

        // Posiciona
        for (int i = 0; i < tamanho; i++) {
            int novoX = x + (direcao == 1 ? i : 0);
            int novoY = y + (direcao == 0 ? i : 0);
            tabuleiro.setEstado(novoX, novoY, Tabuleiro.NAVIO);
        }
        return true;
    }

    public void executarTurno() {
        System.out.println("\n=== Turno de " + jogadorAtual.getNome() + " ===");
        System.out.println("Energia: " + jogadorAtual.getEnergia());
        System.out.println("1. Ataque normal");
        System.out.println("2. Usar habilidade especial");

        int escolha = lerInteiro("Opção: ", 1, 2);
        switch (escolha) {
            case 1 -> ataqueNormal();
            case 2 -> usarHabilidadeEspecial();
        }

        jogadorAtual.recuperarEnergia(1);
        jogadorAtual = (jogadorAtual == jogador1) ? jogador2 : jogador1;
    }

    private void ataqueNormal() {
        int[] xy = lerCoordenadas("Coordenadas do ataque:");
        int x = xy[0];
        int y = xy[1];

        Jogador alvo = (jogadorAtual == jogador1) ? jogador2 : jogador1;
        realizarAtaque(alvo.getTabuleiro(), x, y, 1);
    }

    private void usarHabilidadeEspecial() {
        System.out.println("Habilidades disponíveis:");
        for (int i = 0; i < jogadorAtual.getHabilidades().size(); i++) {
            HabilidadeEspecial h = jogadorAtual.getHabilidades().get(i);
            String status = jogadorAtual.podeUsarHabilidade(i) ? "Disponível" : "Sem energia";
            System.out.printf("%d. %s (Custo: %d, Dano: %d) - %s%n",
                    i + 1, h.getNome(), h.getCustoEnergia(), h.getDano(), status);
        }

        int indice = lerInteiro("Escolha uma habilidade (número): ", 1, jogadorAtual.getHabilidades().size()) - 1;
        if (!jogadorAtual.podeUsarHabilidade(indice)) {
            System.out.println("Energia insuficiente!");
            return;
        }

        int[] xy = lerCoordenadas("Coordenadas de origem:");
        int x = xy[0];
        int y = xy[1];

        int direcao = 0;
        HabilidadeEspecial habilidade = jogadorAtual.getHabilidades().get(indice);
        // Apenas o Cone precisa de direção
        if (habilidade instanceof AtaqueCone) {
            direcao = lerInteiro("Direção (0=Norte, 1=Leste, 2=Sul, 3=Oeste): ", 0, 3);
        }

        List<Posicao> area = habilidade.calcularAreaEfeito(new Posicao(x, y), direcao);
        Jogador alvo = (jogadorAtual == jogador1) ? jogador2 : jogador1;

        System.out.println("Área de efeito calculada. Realizando ataques...");
        for (Posicao pos : area) {
            realizarAtaque(alvo.getTabuleiro(), pos.getX(), pos.getY(), habilidade.getDano());
        }

        jogadorAtual.usarEnergia(habilidade.getCustoEnergia());
    }

    private void realizarAtaque(Tabuleiro tabuleiro, int x, int y, int dano) {
        if (!tabuleiro.posicaoValida(x, y)) return;

        int estado = tabuleiro.getEstado(x, y);
        if (estado == Tabuleiro.NAVIO) {
            tabuleiro.setEstado(x, y, Tabuleiro.DESTRUIDO);
            System.out.printf("Acertou! (%d, %d)%n", x, y);
        } else if (estado == Tabuleiro.AGUA) {
            System.out.printf("Água! (%d, %d)%n", x, y);
        }
    }

    public void iniciar() {
        while (jogoAtivo) {
            executarTurno();
            if (verificarVitoria()) {
                Jogador vencedor = (jogadorAtual == jogador1) ? jogador2 : jogador1;
                System.out.println("\n" + vencedor.getNome() + " venceu o jogo!");
                jogoAtivo = false;
            }
        }
    }

    private boolean verificarVitoria() {
        Jogador alvo = (jogadorAtual == jogador1) ? jogador2 : jogador1;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (alvo.getTabuleiro().getEstado(i, j) == Tabuleiro.NAVIO) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        BatalhaNaval jogo = new BatalhaNaval();
        jogo.iniciar();
    }
}
