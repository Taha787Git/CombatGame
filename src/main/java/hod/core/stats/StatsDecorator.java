package hod.core.stats;

import java.util.Objects;

public abstract class StatsDecorator implements Stats {

    protected final Stats decoratedStats;

    protected StatsDecorator(Stats decoratedStats) {
        this.decoratedStats = Objects.requireNonNull(decoratedStats,"decoratedStats cannot be null");
    }

    @Override
    public int maxHp() {
        return this.decoratedStats.maxHp();
    }

    @Override
    public int attack() {
        return this.decoratedStats.attack();
    }

    @Override
    public int defense() {
        return this.decoratedStats.defense();
    }

    @Override
    public int speed() {
        return this.decoratedStats.speed();
    }
}
