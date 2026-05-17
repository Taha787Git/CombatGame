package hod.combat;

import hod.combat.damage.DamageStrategy;
import hod.core.Character;

import java.util.Objects;

public class BasicAttack implements Action {

    private final DamageStrategy damageStrategy;

    public BasicAttack(DamageStrategy damageStrategy) {
        Objects.requireNonNull(damageStrategy, "Damage strategy cannot be null");
        this.damageStrategy = damageStrategy;
    }

    @Override
    public String getName() {
        return "Basic Attack (" + damageStrategy.getDamageType() + ")";
    }

    @Override
    public void execute(Character actor, Character target) {
        int damage = damageStrategy.computeDamage(actor, target);
        target.takeDamage(damage);

        System.out.printf("%s uses %s on %s and causes %d Damage\n",
                actor.getName(),
                this.getName(),
                target.getName(),
                damage);
    }
}