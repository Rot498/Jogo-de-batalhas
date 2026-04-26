public abstract class Inimigo {
    protected String nome;
    protected int vida;
    protected int ataque;
    protected Defesa defesa;

    public Inimigo(String nome, int vida, int ataque, Defesa defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        apresentar();
    }

    public abstract void apresentar();
    public abstract void morrer();

    public int fazAtaque() {
        return ataque;
    }

    public void receberDano(int dano) {
        dano = defesa.defender(dano);
        if (dano < 0) dano = 0;
        vida -= dano;

        if (vida <= 0) {
            morrer();
        }
    }

    public boolean vivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }
}