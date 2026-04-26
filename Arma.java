
public abstract class Arma {
    protected String nome;
    protected int dano;

    public Arma(String nome, int dano) {
        this.nome = nome;
        this.dano = dano;
    }

    public abstract int usar();

    public String getNome() { return nome; }
}
