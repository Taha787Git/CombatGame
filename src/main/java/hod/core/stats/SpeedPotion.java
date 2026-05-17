package hod.core.stats;

public class SpeedPotion extends StatsDecorator {

    private final int bonusSpeed;

    public SpeedPotion(Stats decoratedStats, int bonusSpeed) {
        super(decoratedStats);
        this.bonusSpeed = bonusSpeed;
    }

    @Override
    public int speed() {
        return decoratedStats.speed() + bonusSpeed;
    }
}