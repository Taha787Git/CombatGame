package hod.core.stats;

public class StatsAttackDecorator extends StatsDecorator {
    private final int bonusAttack;

    public StatsAttackDecorator(Stats decoratedStats, int bonusAttack) {
        super(decoratedStats);
        this.bonusAttack = bonusAttack;
    }

    @Override
    public int attack() {
        return this.decoratedStats.attack() + this.bonusAttack;
    }
}
