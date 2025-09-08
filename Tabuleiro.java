// Representa o tabuleiro do jogo (10x10)
public class Tabuleiro {
    private static final int TAMANHO = 10;
    private final int[][] grid;

    // Estados das células
    public static final int AGUA = 0;
    public static final int NAVIO = 1;
    public static final int DESTRUIDO = 2;

    public Tabuleiro() {
        grid = new int[TAMANHO][TAMANHO];
        inicializarTabuleiro();
    }

    private void inicializarTabuleiro() {
        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                grid[i][j] = AGUA;
            }
        }
    }

    public boolean posicaoValida(int x, int y) {
        return x >= 0 && x < TAMANHO && y >= 0 && y < TAMANHO;
    }

    public int getEstado(int x, int y) {
        if (!posicaoValida(x, y)) return -1;
        return grid[x][y];
    }

    public void setEstado(int x, int y, int estado) {
        if (posicaoValida(x, y)) {
            grid[x][y] = estado;
        }
    }
}