import java.util.List;

// Classe base para todas as habilidades especiais
public abstract class HabilidadeEspecial {
    protected final String nome;
    protected final int custoEnergia;
    protected final int dano;

    protected HabilidadeEspecial(String nome, int custoEnergia, int dano) {
        this.nome = nome;
        this.custoEnergia = custoEnergia;
        this.dano = dano;
    }

    // Cada habilidade calcula sua área de efeito
    public abstract List<Posicao> calcularAreaEfeito(Posicao origem, int direcao);

    public String getNome() { return nome; }
    public int getCustoEnergia() { return custoEnergia; }
    public int getDano() { return dano; }
}
