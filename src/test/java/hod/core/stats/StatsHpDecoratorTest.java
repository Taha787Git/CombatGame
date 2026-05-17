package hod.core.stats;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("StatsHpDecorator")
class StatsHpDecoratorTest {

    private static final BaseStats BASE = new BaseStats(20, 5, 2, 3);

    @Test
    @DisplayName("adds the bonus to maxHp of the decorated stats")
    void givenBonusHp_whenGettingMaxHp_thenReturnsBaseMaxHpPlusBonus() {
        Stats decorated = new StatsHpDecorator(BASE, 10);

        assertEquals(BASE.maxHp() + 10, decorated.maxHp());
    }

    @Test
    @DisplayName("delegates attack, defense and speed unchanged to the decorated stats")
    void givenBonusHp_whenGettingOtherStats_thenReturnsValuesFromDecoratedStats() {
        Stats decorated = new StatsHpDecorator(BASE, 10);

        assertEquals(BASE.attack(), decorated.attack());
        assertEquals(BASE.defense(), decorated.defense());
        assertEquals(BASE.speed(), decorated.speed());
    }

    @Test
    @DisplayName("sums bonuses when stacked with another StatsHpDecorator")
    void givenStackedHpDecorators_whenGettingMaxHp_thenBonusesAreSummed() {
        Stats decorated = new StatsHpDecorator(new StatsHpDecorator(BASE, 7), 10);

        assertEquals(BASE.maxHp() + 17, decorated.maxHp());
    }

    @Test
    @DisplayName("throws NullPointerException when decorated stats is null")
    void givenNullDecoratedStats_whenConstructing_thenThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> new StatsHpDecorator(null, 10));
    }
}
