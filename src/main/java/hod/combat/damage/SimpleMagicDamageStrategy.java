package hod.combat.damage;

import hod.core.Character;
import hod.core.stats.Stats;

// Very naive: magic damage equals attack * 2
public class SimpleMagicDamageStrategy implements DamageStrategy {

    @Override
    public DamageType getDamageType() {
        return DamageType.ARCANE;
    }

    @Override
    public int computeDamage(Character attacker, Character defender) {
        Stats aStats = attacker.getStats();

        return Math.max(1, aStats.attack() * 2);
    }
}