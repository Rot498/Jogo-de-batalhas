public class Orc extends Inimigo {
    public Orc() {
        super("Orc", 50, 12, new DefesaBloqueio());
    }

    public void apresentar() {
        System.out.println("Orc: Vou esmagar você!");
    }

    public void morrer() {
        System.out.println("Orc: Não... derrotado...");
    }
}