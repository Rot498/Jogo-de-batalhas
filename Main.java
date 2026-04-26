
public class Main {
    public static void main(String[] args) {

        Jogador jogador = new Jogador();

        Inimigo[] inimigos = {
            new Orc(),
            new Esqueleto(),
            new MagoNegro()
        };

        String[] resultados = new String[3];

  for (int i = 0; i < inimigos.length; i++) {

    Batalha batalha = new Batalha();
    batalha.lutar(jogador, inimigos[i]);

    resultados[i] = batalha.getVencedor();

    if (!jogador.vivo()) {
        System.out.println("\nVocê morreu! Fim de jogo.");
        break;
    }

    jogador.restaurarVida();
}

        System.out.println("\nResultados:");
        for (int i = 0; i < inimigos.length; i++) {
            System.out.println(inimigos[i].getNome() + ": " + resultados[i]);
        }
    }
}
