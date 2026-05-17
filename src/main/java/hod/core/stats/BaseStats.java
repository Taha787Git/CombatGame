package hod.core.stats;

public record BaseStats(int maxHp, int attack, int defense, int speed) implements Stats {
    public BaseStats {
        if (maxHp <= 0 || attack < 0 || defense < 0 || speed < 0) {
            throw new IllegalArgumentException("Invalid Stats: maxHp=" + maxHp + ", attack=" + attack + ", defense=" + defense + ", speed=" + speed);
        }
    }
}
