
import java.util.Scanner;

public class Jogador {
    String nome;
    int vida = 100;
    int vidaMax = 100;
    Arma curta;
    Arma longa;

    public Jogador() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();

        System.out.println("1-Espada 2-Faca");
        int op = sc.nextInt();
        curta = (op == 1) ? new Espada() : new Faca();

        System.out.println("1-Arco 2-Pistola");
        op = sc.nextInt();
        longa = (op == 1) ? new Arco() : new Pistola();
    }

   public int atacar() {
    Scanner sc = new Scanner(System.in);

    System.out.println("\nEscolha arma:");

    System.out.println("1-" + curta.getNome());

    if (longa instanceof Arco) {
        Arco a = (Arco) longa;
        System.out.println("2-" + longa.getNome() + " (munição: " + a.getMunicao() + ")");
    } else if (longa instanceof Pistola) {
        Pistola p = (Pistola) longa;
        System.out.println("2-" + longa.getNome() + " (munição: " + p.getMunicao() + ")");
    }

    int op = sc.nextInt();

    int dano = (op == 1) ? curta.usar() : longa.usar();

    if (dano == 0 && op == 2) {
        System.out.println("Sem munição! Ataque falhou.");
    }

    return dano;
}

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public boolean vivo() {
        return vida > 0;
    }

    public void restaurarVida() {
        vida = vidaMax;
    }
}
