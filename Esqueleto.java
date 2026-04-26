public class Esqueleto extends Inimigo {
    public Esqueleto() {
        super("Esqueleto", 40, 10, new DefesaEsquiva());
    }

    public void apresentar() {
        System.out.println("Esqueleto: *barulho de ossos*");
    }

    public void morrer() {
        System.out.println("Esqueleto virou pó!");
    }
}