package hod.core.stats;

public class StatsHpDecorator extends StatsDecorator {
    private final int bonusHp;

    public StatsHpDecorator(Stats decoratedStats, int bonusHp) {
        super(decoratedStats);
        this.bonusHp = bonusHp;
    }

    @Override
    public int maxHp() {
        return decoratedStats.maxHp() + this.bonusHp;
    }
}
