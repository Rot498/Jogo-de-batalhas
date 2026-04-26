
public class DefesaHibrida extends Defesa {
    public int defender(int dano) {
        if (Math.random() < 0.5) return 0;
        return dano - 3;
    }
}
