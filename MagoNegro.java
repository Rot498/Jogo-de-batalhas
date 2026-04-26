public class MagoNegro extends Inimigo {
    public MagoNegro() {
        super("Mago Negro", 35, 18, new DefesaHibrida());
    }

    public void apresentar() {
        System.out.println("Mago Negro: Sua alma será minha!");
    }

    public void morrer() {
        System.out.println("Mago Negro: Isso não acabou...");
    }

    @Override
    public int fazAtaque() {
        if (Math.random() < 0.3) {
            System.out.println("Mago falhou o ataque!");
            return 0;
        }
        int bonus = (int)(Math.random() * 10);
        return ataque + bonus;
    }
}