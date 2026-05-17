package hod.combat;

import hod.combat.damage.PhysicalDamageStrategy;
import hod.core.Character;
import hod.core.stats.BaseStats;
import hod.core.stats.Stats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BasicAttack")
class BasicAttackTest {

    @Mock
    private Character actor;

    @Mock
    private Character target;

    @Test
    @DisplayName("deals attack minus defense damage to the target")
    void givenActorAndTarget_whenExecuting_thenDealsAttackMinusDefenseDamage() {
        BasicAttack basicAttack = new BasicAttack(new PhysicalDamageStrategy());
        Stats actorStats = new BaseStats(10, 8, 0, 1);
        Stats targetStats = new BaseStats(10, 2, 3, 1);

        when(actor.getStats()).thenReturn(actorStats);
        when(target.getStats()).thenReturn(targetStats);
        when(actor.getName()).thenReturn("Attacker");
        when(target.getName()).thenReturn("Defender");

        basicAttack.execute(actor, target);

        verify(target).takeDamage(5); // 8 - 3
    }

    @Test
    @DisplayName("deals at least 1 damage when target defense is higher than attack")
    void givenHighDefenseTarget_whenExecuting_thenDealsAtLeastOneDamage() {
        BasicAttack basicAttack = new BasicAttack(new PhysicalDamageStrategy());
        Stats actorStats = new BaseStats(10, 2, 0, 1);
        Stats targetStats = new BaseStats(10, 3, 10, 1);

        when(actor.getStats()).thenReturn(actorStats);
        when(target.getStats()).thenReturn(targetStats);
        when(actor.getName()).thenReturn("Attacker");
        when(target.getName()).thenReturn("Tank");

        basicAttack.execute(actor, target);

        verify(target).takeDamage(1);
    }

    @Test
    @DisplayName("throws NullPointerException when constructed with null DamageStrategy")
    void givenNullDamageStrategy_whenConstructing_thenThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> new BasicAttack(null));
    }

    @Test
    @DisplayName("uses damage strategy's type in its name")
    void givenPhysicalDamageStrategy_whenGettingName_thenContainsPhysicalType() {
        BasicAttack basicAttack = new BasicAttack(new PhysicalDamageStrategy());

        String name = basicAttack.getName();

        assertEquals("Basic Attack (PHYSICAL)", name);
    }
}