package hod.core.stats;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("BaseStats")
class BaseStatsTest {

    @Test
    @DisplayName("constructs stats with given values")
    void givenValidValues_whenConstructing_thenCreatesStatsWithThoseValues() {
        int maxHp = 10;
        int attack = 5;
        int defense = 3;
        int speed = 2;

        BaseStats stats = new BaseStats(maxHp, attack, defense, speed);

        assertEquals(maxHp, stats.maxHp());
        assertEquals(attack, stats.attack());
        assertEquals(defense, stats.defense());
        assertEquals(speed, stats.speed());
    }

    @ParameterizedTest(name = "maxHp={0}, attack={1}, defense={2}, speed={3}")
    @CsvSource({
            "0, 1, 1, 1",
            "-1, 1, 1, 1",
            "10, -1, 1, 1",
            "10, 1, -1, 1",
            "10, 1, 1, -1"
    })
    @DisplayName("throws IllegalArgumentException for invalid values")
    void givenInvalidValues_whenConstructing_thenThrowsIllegalArgumentException(
            int maxHp, int attack, int defense, int speed
    ) {
        assertThrows(IllegalArgumentException.class,
                () -> new BaseStats(maxHp, attack, defense, speed));
    }
}
