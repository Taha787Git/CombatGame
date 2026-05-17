package hod.combat.damage;

import hod.core.Character;
import hod.core.stats.BaseStats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("SimpleMagicDamageStrategy")
class SimpleMagicDamageStrategyTest {

    private final SimpleMagicDamageStrategy strategy = new SimpleMagicDamageStrategy();

    @Test
    @DisplayName("returns ARCANE damage type")
    void givenStrategy_whenGettingDamageType_thenReturnsArcane() {
        DamageType result = strategy.getDamageType();

        assertEquals(DamageType.ARCANE, result);
    }

    @Test
    @DisplayName("computes double the attacker's attack as damage")
    void givenAttackerAndDefender_whenComputingDamage_thenReturnsDoubleAttack() {
        Character attacker = new Character("Mage", new BaseStats(10, 5, 0, 1));
        Character defender = new Character("Target", new BaseStats(10, 2, 8, 1));

        int damage = strategy.computeDamage(attacker, defender);

        assertEquals(10, damage); // 5 * 2
    }

    @Test
    @DisplayName("ignores defender's defense stat")
    void givenHighDefenseDefender_whenComputingDamage_thenDefenseIsIgnored() {
        Character attacker = new Character("Mage", new BaseStats(10, 4, 0, 1));
        Character lowDefenseTarget = new Character("Weak", new BaseStats(10, 1, 1, 1));
        Character highDefenseTarget = new Character("Tank", new BaseStats(10, 1, 99, 1));

        int damageLow = strategy.computeDamage(attacker, lowDefenseTarget);
        int damageHigh = strategy.computeDamage(attacker, highDefenseTarget);

        assertEquals(damageLow, damageHigh);
    }

    @Test
    @DisplayName("returns at least 1 damage when attack is zero")
    void givenZeroAttack_whenComputingDamage_thenReturnsMinimumOne() {
        Character attacker = new Character("Weak Mage", new BaseStats(10, 0, 0, 1));
        Character defender = new Character("Target", new BaseStats(10, 5, 5, 1));

        int damage = strategy.computeDamage(attacker, defender);

        assertEquals(1, damage);
    }
}
