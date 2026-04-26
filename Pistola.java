
public class Pistola extends Arma {
    private int municao = 2;
    public Pistola() { super("Pistola", 20); }

    public int usar() {
        if (municao > 0) {
            municao--;
            return dano;
        }
        return 0;
    }

    public int getMunicao() { return municao; }
}
