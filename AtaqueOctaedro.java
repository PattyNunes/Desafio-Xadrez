import java.util.ArrayList;
import java.util.List;

// Habilidade em losango (distância Manhattan) raio 2
public class AtaqueOctaedro extends HabilidadeEspecial {
    private final int raio;

    public AtaqueOctaedro() {
        super("Ataque Octaédrico", 4, 2);
        this.raio = 2;
    }

    @Override
    public List<Posicao> calcularAreaEfeito(Posicao origem, int direcao) {
        List<Posicao> posicoes = new ArrayList<>();
        int x = origem.getX();
        int y = origem.getY();

        for (int i = -raio; i <= raio; i++) {
            for (int j = -raio; j <= raio; j++) {
                if (Math.abs(i) + Math.abs(j) <= raio) {
                    posicoes.add(new Posicao(x + i, y + j));
                }
            }
        }
        return posicoes;
    }
}
