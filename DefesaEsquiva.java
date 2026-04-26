
public class DefesaEsquiva extends Defesa {
    public int defender(int dano) {
        return Math.random() < 0.5 ? 0 : dano;
    }
}
