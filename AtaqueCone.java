import java.util.ArrayList;
import java.util.List;

// Habilidade em formato de cone, direcional
public class AtaqueCone extends HabilidadeEspecial {
    private final int alcance;

    public AtaqueCone() {
        super("Ataque Cone", 3, 1);
        this.alcance = 3;
    }

    @Override
    public List<Posicao> calcularAreaEfeito(Posicao origem, int direcao) {
        List<Posicao> posicoes = new ArrayList<>();
        int x = origem.getX();
        int y = origem.getY();

        // 0=Norte, 1=Leste, 2=Sul, 3=Oeste
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};

        for (int dist = 1; dist <= alcance; dist++) {
            int largura = dist; // cone abre a cada passo
            for (int offset = -largura; offset <= largura; offset++) {
                int novoX = x + (dx[direcao] * dist);
                int novoY = y + (dy[direcao] * dist);

                // deslocamento perpendicular
                if (direcao % 2 == 0) { // Norte/Sul
                    novoY += offset;
                } else { // Leste/Oeste
                    novoX += offset;
                }

                posicoes.add(new Posicao(novoX, novoY));
            }
        }

        return posicoes;
    }
}
