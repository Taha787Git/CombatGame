package hod.combat.damage;

import hod.core.Character;

public interface DamageStrategy {

    DamageType getDamageType();

    int computeDamage(Character attacker, Character defender);
}