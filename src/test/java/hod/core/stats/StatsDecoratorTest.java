package hod.core.stats;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("StatsDecorator")
class StatsDecoratorTest {

    private static final BaseStats BASE = new BaseStats(20, 5, 2, 3);

    @Test
    @DisplayName("resolves all stats correctly when an HP decorator wraps an attack decorator")
    void givenHpDecoratorWrappingAttackDecorator_whenGettingStats_thenAllValuesResolveCorrectly() {
        Stats decorated = new StatsHpDecorator(new StatsAttackDecorator(BASE, 7), 10);

        assertEquals(BASE.maxHp() + 10, decorated.maxHp());
        assertEquals(BASE.attack() + 7, decorated.attack());
        assertEquals(BASE.defense(), decorated.defense());
        assertEquals(BASE.speed(), decorated.speed());
    }

    @Test
    @DisplayName("resolves all stats correctly regardless of decoration order")
    void givenAttackDecoratorWrappingHpDecorator_whenGettingStats_thenAllValuesResolveCorrectly() {
        Stats decorated = new StatsAttackDecorator(new StatsHpDecorator(BASE, 10), 7);

        assertEquals(BASE.maxHp() + 10, decorated.maxHp());
        assertEquals(BASE.attack() + 7, decorated.attack());
        assertEquals(BASE.defense(), decorated.defense());
        assertEquals(BASE.speed(), decorated.speed());
    }
}
