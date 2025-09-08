import java.util.ArrayList;
import java.util.List;

// Habilidade em cruz (cardinais)
public class AtaqueCruz extends HabilidadeEspecial {
    private final int alcance;

    public AtaqueCruz() {
        super("Ataque Cruz", 2, 1);
        this.alcance = 2;
    }

    @Override
    public List<Posicao> calcularAreaEfeito(Posicao origem, int direcao) {
        List<Posicao> posicoes = new ArrayList<>();
        int x = origem.getX();
        int y = origem.getY();

        posicoes.add(new Posicao(x, y)); // opcional: incluir centro

        for (int i = 1; i <= alcance; i++) {
            posicoes.add(new Posicao(x, y + i)); // direita
            posicoes.add(new Posicao(x, y - i)); // esquerda
            posicoes.add(new Posicao(x + i, y)); // baixo
            posicoes.add(new Posicao(x - i, y)); // cima
        }

        return posicoes;
    }
}
