package hod.combat.damage;

import hod.core.Character;
import hod.core.stats.BaseStats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("PhysicalDamageStrategy")
class PhysicalDamageStrategyTest {

    private final PhysicalDamageStrategy strategy = new PhysicalDamageStrategy();

    @Test
    @DisplayName("returns PHYSICAL damage type")
    void givenStrategy_whenGettingDamageType_thenReturnsPhysical() {
        DamageType result = strategy.getDamageType();

        assertEquals(DamageType.PHYSICAL, result);
    }

    @Test
    @DisplayName("computes attack minus defense as damage")
    void givenAttackerAndDefender_whenComputingDamage_thenReturnsAttackMinusDefense() {
        Character attacker = new Character("Attacker", new BaseStats(10, 8, 0, 1));
        Character defender = new Character("Defender", new BaseStats(10, 2, 3, 1));

        int damage = strategy.computeDamage(attacker, defender);

        assertEquals(5, damage); // 8 - 3
    }

    @Test
    @DisplayName("returns at least 1 damage when defense exceeds attack")
    void givenHighDefenseDefender_whenComputingDamage_thenReturnsMinimumOne() {
        Character attacker = new Character("Attacker", new BaseStats(10, 2, 0, 1));
        Character defender = new Character("Defender", new BaseStats(10, 0, 10, 1));

        int damage = strategy.computeDamage(attacker, defender);

        assertEquals(1, damage);
    }
}
