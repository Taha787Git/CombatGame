package hod.combat;

import hod.core.Character;
import hod.core.stats.BaseStats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Battle")
class BattleTest {

    @Test
    @DisplayName("lets the first character win when both have equal stats due to turn order")
    void givenEqualStats_whenFighting_thenFirstCharacterWinsDueToTurnOrder() {
        Character first = new Character("First",
                new BaseStats(10, 5, 0, 1));
        Character second = new Character("Second",
                new BaseStats(10, 5, 0, 1));
        Battle battle = new Battle(first, second);

        battle.fight();

        assertTrue(first.isAlive());
        assertFalse(second.isAlive());
    }

    @Test
    @DisplayName("lets the stronger second character win the battle")
    void givenStrongerSecondCharacter_whenFighting_thenSecondCharacterWins() {
        Character first = new Character("Glass Cannon",
                new BaseStats(5, 3, 0, 1));
        Character second = new Character("Tank",
                new BaseStats(20, 5, 0, 1));
        Battle battle = new Battle(first, second);

        battle.fight();

        assertFalse(first.isAlive());
        assertTrue(second.isAlive());
    }

    @Test
    @DisplayName("does not resurrect a dead character and keeps the other alive")
    void givenDeadCharacterBeforeFight_whenFighting_thenOtherCharacterRemainsAlive() {
        Character first = new Character("Wounded",
                new BaseStats(10, 5, 0, 1));
        Character second = new Character("Healthy",
                new BaseStats(10, 5, 0, 1));

        first.takeDamage(10);
        Battle battle = new Battle(first, second);

        battle.fight();

        assertFalse(first.isAlive());
        assertTrue(second.isAlive());
    }

    @Test
    @DisplayName("throws NullPointerException when first character is null")
    void givenNullFirstCharacter_whenConstructingBattle_thenThrowsNullPointerException() {
        Character second = new Character("Second", new BaseStats(10, 5, 0, 1));

        assertThrows(NullPointerException.class,
                () -> new Battle(null, second));
    }

    @Test
    @DisplayName("throws NullPointerException when second character is null")
    void givenNullSecondCharacter_whenConstructingBattle_thenThrowsNullPointerException() {
        Character first = new Character("First", new BaseStats(10, 5, 0, 1));

        assertThrows(NullPointerException.class,
                () -> new Battle(first, null));
    }
}