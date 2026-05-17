package hod.combat.damage;

import hod.core.Character;
import hod.core.stats.Stats;

// Basic physical damage: attack - defense, min 1
public class PhysicalDamageStrategy implements DamageStrategy {

    @Override
    public DamageType getDamageType() {
        return DamageType.PHYSICAL;
    }

    @Override
    public int computeDamage(Character attacker, Character defender) {
        Stats aStats = attacker.getStats();
        Stats dStats = defender.getStats();

        int rawDamage = aStats.attack() - dStats.defense();
        return Math.max(1, rawDamage);
    }
}