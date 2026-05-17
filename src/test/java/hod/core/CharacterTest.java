package hod.core;

import hod.core.stats.BaseStats;
import hod.core.stats.Stats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Character")
class CharacterTest {

    private static BaseStats defaultStats() {
        return new BaseStats(20, 5, 2, 3);
    }

    @Test
    @DisplayName("initializes fields correctly for valid name and stats")
    void givenValidNameAndStats_whenConstructing_thenFieldsAreInitializedCorrectly() {
        String name = "Hero";
        Stats stats = defaultStats();

        Character character = new Character(name, stats);

        assertEquals(name, character.getName());
        assertEquals(stats, character.getStats());
        assertEquals(stats.maxHp(), character.getCurrentHp());
        assertTrue(character.isAlive());
    }

    @Test
    @DisplayName("throws NullPointerException for null name")
    void givenNullName_whenConstructing_thenThrowsNullPointerException() {
        Stats stats = defaultStats();

        assertThrows(NullPointerException.class,
                () -> new Character(null, stats));
    }

    @Test
    @DisplayName("throws IllegalArgumentException for blank name")
    void givenBlankName_whenConstructing_thenThrowsIllegalArgumentException() {
        Stats stats = defaultStats();

        assertThrows(IllegalArgumentException.class,
                () -> new Character("   ", stats));
    }

    @Test
    @DisplayName("decreases HP when taking damage and does not go below zero")
    void givenDamage_whenTakingDamage_thenHpDecreasesAndIsNotNegative() {
        Character character = new Character("Test", new BaseStats(10, 3, 2, 1));

        character.takeDamage(4);
        int hpAfterFirstHit = character.getCurrentHp();

        character.takeDamage(10);
        int hpAfterSecondHit = character.getCurrentHp();

        assertEquals(6, hpAfterFirstHit);
        assertEquals(0, hpAfterSecondHit);
        assertFalse(character.isAlive());
    }

    @Test
    @DisplayName("throws IllegalArgumentException for negative damage")
    void givenNegativeDamage_whenTakingDamage_thenThrowsIllegalArgumentException() {
        Character character = new Character("Test", defaultStats());

        assertThrows(IllegalArgumentException.class,
                () -> character.takeDamage(-1));
    }

    @Test
    @DisplayName("heals up to max HP and not beyond")
    void givenHealAmount_whenHealing_thenHpIncreasesUpToMaxHp() {
        Stats stats = new BaseStats(10, 3, 2, 1);
        Character character = new Character("Healer", stats);
        character.takeDamage(7); // HP = 3

        character.heal(5);
        int hpAfterFirstHeal = character.getCurrentHp();

        character.heal(10);
        int hpAfterSecondHeal = character.getCurrentHp();

        assertEquals(8, hpAfterFirstHeal);
        assertEquals(10, hpAfterSecondHeal);
    }

    @Test
    @DisplayName("throws IllegalArgumentException for negative heal amount")
    void givenNegativeHealAmount_whenHealing_thenThrowsIllegalArgumentException() {
        Character character = new Character("Test", defaultStats());

        assertThrows(IllegalArgumentException.class,
                () -> character.heal(-5));
    }

    @Test
    @DisplayName("applies attack potion bonus on top of base stats")
    void givenAttackPotion_whenDrinking_thenAttackBonusIsAppliedToStats() {
        Stats base = defaultStats();
        Character character = new Character("Hero", base);

        character.drink(new AttackPotion());
        Stats result = character.getStats();

        assertEquals(base.attack() + AttackPotion.BONUS_ATTACK, result.attack());
        assertEquals(base.maxHp(), result.maxHp());
        assertEquals(base.defense(), result.defense());
        assertEquals(base.speed(), result.speed());
    }

    @Test
    @DisplayName("stacks bonuses from different potion types")
    void givenAttackAndLifePotions_whenDrinking_thenBothBonusesAreApplied() {
        Stats base = defaultStats();
        Character character = new Character("Hero", base);

        character.drink(new AttackPotion());
        character.drink(new LifePotion());
        Stats result = character.getStats();

        assertEquals(base.maxHp() + LifePotion.BONUS_HP, result.maxHp());
        assertEquals(base.attack() + AttackPotion.BONUS_ATTACK, result.attack());
        assertEquals(base.defense(), result.defense());
        assertEquals(base.speed(), result.speed());
    }

    @Test
    @DisplayName("reverts to base stats when the only potion is removed")
    void givenDrunkPotion_whenRemoving_thenStatsRevertToBase() {
        Stats base = defaultStats();
        Character character = new Character("Hero", base);
        AttackPotion potion = new AttackPotion();
        character.drink(potion);

        character.removePotion(potion);

        assertEquals(base, character.getStats());
    }

    @Test
    @DisplayName("keeps remaining potion bonuses after removing one from a stack")
    void givenMultiplePotions_whenRemovingOne_thenRemainingBonusesArePreserved() {
        Stats base = defaultStats();
        Character character = new Character("Hero", base);
        AttackPotion attackPotion = new AttackPotion();
        LifePotion lifePotion = new LifePotion();
        character.drink(attackPotion);
        character.drink(lifePotion);

        character.removePotion(attackPotion);
        Stats result = character.getStats();

        assertEquals(base.attack(), result.attack());
        assertEquals(base.maxHp() + LifePotion.BONUS_HP, result.maxHp());
    }

    @Test
    @DisplayName("tracks consumed potions in the potion list")
    void givenPotions_whenDrinking_thenPotionsAreListedInOrder() {
        Character character = new Character("Hero", defaultStats());
        AttackPotion attackPotion = new AttackPotion();
        LifePotion lifePotion = new LifePotion();

        character.drink(attackPotion);
        character.drink(lifePotion);

        assertEquals(2, character.getPotions().size());
        assertTrue(character.getPotions().contains(attackPotion));
        assertTrue(character.getPotions().contains(lifePotion));
    }
}
