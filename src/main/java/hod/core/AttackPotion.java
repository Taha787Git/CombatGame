package hod.core;

import hod.core.stats.Stats;
import hod.core.stats.StatsAttackDecorator;

public class AttackPotion implements Potion {

    public static final int BONUS_ATTACK = 3;

    @Override
    public Stats decorate(Stats stats) {
        return new StatsAttackDecorator(stats, BONUS_ATTACK);
    }
}
