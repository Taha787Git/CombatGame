package hod.core.stats;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("StatsAttackDecorator")
class StatsAttackDecoratorTest {

    private static final BaseStats BASE = new BaseStats(20, 5, 2, 3);

    @Test
    @DisplayName("adds the bonus to attack of the decorated stats")
    void givenBonusAttack_whenGettingAttack_thenReturnsBaseAttackPlusBonus() {
        Stats decorated = new StatsAttackDecorator(BASE, 7);

        assertEquals(BASE.attack() + 7, decorated.attack());
    }

    @Test
    @DisplayName("delegates maxHp, defense and speed unchanged to the decorated stats")
    void givenBonusAttack_whenGettingOtherStats_thenReturnsValuesFromDecoratedStats() {
        Stats decorated = new StatsAttackDecorator(BASE, 7);

        assertEquals(BASE.maxHp(), decorated.maxHp());
        assertEquals(BASE.defense(), decorated.defense());
        assertEquals(BASE.speed(), decorated.speed());
    }

    @Test
    @DisplayName("sums bonuses when stacked with another StatsAttackDecorator")
    void givenStackedAttackDecorators_whenGettingAttack_thenBonusesAreSummed() {
        Stats decorated = new StatsAttackDecorator(new StatsAttackDecorator(BASE, 4), 7);

        assertEquals(BASE.attack() + 11, decorated.attack());
    }

    @Test
    @DisplayName("throws NullPointerException when decorated stats is null")
    void givenNullDecoratedStats_whenConstructing_thenThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> new StatsAttackDecorator(null, 7));
    }
}
