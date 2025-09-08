import java.util.ArrayList;
import java.util.List;

// Representa um jogador, com tabuleiro e energia
public class Jogador {
    private final String nome;
    private final Tabuleiro tabuleiro;
    private int energia;
    private final List<HabilidadeEspecial> habilidades;

    public Jogador(String nome) {
        this.nome = nome;
        this.tabuleiro = new Tabuleiro();
        this.energia = 10; // energia inicial
        this.habilidades = new ArrayList<>();

        habilidades.add(new AtaqueCone());
        habilidades.add(new AtaqueCruz());
        habilidades.add(new AtaqueOctaedro());
    }

    public boolean podeUsarHabilidade(int indiceHabilidade) {
        if (indiceHabilidade < 0 || indiceHabilidade >= habilidades.size()) return false;
        HabilidadeEspecial h = habilidades.get(indiceHabilidade);
        return energia >= h.getCustoEnergia();
    }

    public void usarEnergia(int custo) {
        energia = Math.max(0, energia - custo);
    }

    public void recuperarEnergia(int quantidade) {
        energia = Math.min(15, energia + quantidade);
    }

    public String getNome() { return nome; }
    public Tabuleiro getTabuleiro() { return tabuleiro; }
    public int getEnergia() { return energia; }
    public List<HabilidadeEspecial> getHabilidades() { return habilidades; }
}
