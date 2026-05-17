package hod.core.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
class speedTest {


    @Test
    void speedPotionSchouldIncreaseSpeed() {

        Stats base = new BaseStats(100, 10, 5, 10);

        Stats boosted = new SpeedPotion(base, 5);

        assertEquals(15, boosted.speed());
    }

    @Test
    void defensePotionShouldIncreaseDefense() {

        Stats base = new BaseStats(100, 10, 5, 10);

        Stats boosted = new DefensePotion(base, 3);

        assertEquals(8, boosted.defense());
    }

    @Test
    void maxPowerPotionShouldOverrideStats(){

        Stats base = new BaseStats(100, 5, 3, 8);

        Stats boosted = new MaxPowerPotion(base);

        assertEquals(15, boosted.attack());
        assertEquals(10, boosted.defense());
    }
}