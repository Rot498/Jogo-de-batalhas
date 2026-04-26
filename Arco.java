
public class Arco extends Arma {
    private int municao = 3;
    public Arco() { super("Arco", 15); }

    public int usar() {
        if (municao > 0) {
            municao--;
            return dano;
        }
        return 0;
    }

    public int getMunicao() { return municao; }
}
