package hod.combat;

import hod.core.Character;
import hod.core.stats.BaseStats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ActionFactory")
class ActionFactoryTest {

    @Test
    @DisplayName("createBasicPhysicalAttack returns an action dealing physical damage (attack - defense, min 1)")
    void givenFactory_whenCreatingBasicPhysicalAttack_thenDealsPhysicalDamage() {
        // arrange
        Character attacker = new Character("Attacker", new BaseStats(10, 8, 0, 1));
        Character defender = new Character("Defender", new BaseStats(10, 2, 3, 1));

        Action action = ActionFactory.createBasicPhysicalAttack();

        // act
        action.execute(attacker, defender);

        // assert: 8 - 3 = 5 damage, defender HP: 10 - 5 = 5
        assertEquals(5, defender.getCurrentHp());
    }

    @Test
    @DisplayName("createBasicMagicAttack returns an action dealing double attack as damage")
    void givenFactory_whenCreatingBasicMagicAttack_thenDealsDoubleAttackDamage() {
        // arrange
        Character attacker = new Character("Mage", new BaseStats(20, 5, 0, 1));
        Character defender = new Character("Target", new BaseStats(20, 2, 8, 1));

        Action action = ActionFactory.createBasicMagicAttack();

        // act
        action.execute(attacker, defender);

        // assert: 5 * 2 = 10 damage, defender HP: 20 - 10 = 10
        assertEquals(10, defender.getCurrentHp());
    }

    @Test
    @DisplayName("createDefaultAttackFor currently creates a physical basic attack")
    void givenFactory_whenCreatingDefaultAttackFor_thenBehavesLikePhysicalAttack() {
        // arrange
        Character attacker = new Character("Attacker", new BaseStats(10, 8, 0, 1));
        Character defender = new Character("Defender", new BaseStats(10, 2, 3, 1));

        Action defaultAttack = ActionFactory.createDefaultAttackFor(attacker);

        // act
        defaultAttack.execute(attacker, defender);

        // assert: behavior matches physical damage: 8 - 3 = 5, defender HP: 10 - 5 = 5
        assertEquals(5, defender.getCurrentHp());
    }
}