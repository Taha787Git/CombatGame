package hod.core.stats;

public class DefensePotion extends StatsDecorator {

    private final int bonusDefense;

    public DefensePotion(Stats decoratedStats, int bonusDefense) {
        super(decoratedStats);
        this.bonusDefense = bonusDefense;
    }

    @Override
    public int defense() {
        return decoratedStats.defense() + bonusDefense;
    }
}
