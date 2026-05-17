package hod.combat;

import hod.combat.damage.PhysicalDamageStrategy;
import hod.combat.damage.SimpleMagicDamageStrategy;
import hod.core.Character;

public final class ActionFactory {

    private ActionFactory() {
        // utility class, should not be instantiated
    }

    public static Action createBasicPhysicalAttack() {
        return new BasicAttack(new PhysicalDamageStrategy());
    }

    public static Action createBasicMagicAttack() {
        return new BasicAttack(new SimpleMagicDamageStrategy());
    }

    // Example: choose based on attacker class or stats (later)
    public static Action createDefaultAttackFor(Character attacker) {
        // For now: always physical; later you might inspect attacker class
        return createBasicPhysicalAttack();
    }
}