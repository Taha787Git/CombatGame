package hod.core;

import hod.core.stats.Stats;
import hod.core.stats.StatsHpDecorator;

public class LifePotion implements Potion {

    public static final int BONUS_HP = 10;

    @Override
    public Stats decorate(Stats stats) {
        return new StatsHpDecorator(stats, BONUS_HP);
    }
}
