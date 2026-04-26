
public class Batalha {
    private String vencedor;

    public void lutar(Jogador j, Inimigo i) {
    System.out.println("\n=== Batalha contra " + i.getNome() + " ===");

    while (j.vivo() && i.vivo()) {

        int danoJogador = j.atacar();
        System.out.println(j.nome + " causou " + danoJogador + " de dano!");
        i.receberDano(danoJogador);

        if (i.vivo()) {
            int danoInimigo = i.fazAtaque();
            System.out.println(i.getNome() + " atacou com " + danoInimigo);
            j.receberDano(danoInimigo);
        }
    }

    vencedor = j.vivo() ? j.nome : i.getNome();
}

    public String getVencedor() {
        return vencedor;
    }
}