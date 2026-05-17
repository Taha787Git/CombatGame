package hod.combat;

import hod.combat.damage.PhysicalDamageStrategy;
import hod.core.Character;

import java.util.Objects;

public class Battle {

    private final Character first;
    private final Character second;

    public Battle(Character first, Character second) {
        Objects.requireNonNull(first, "First character cannot be null");
        Objects.requireNonNull(second, "Second character cannot be null");
        this.first = first;
        this.second = second;
    }

    public void fight() {
        System.out.println("Battle starts: " + first.getFullInformation() + " vs. " + second.getFullInformation());

        var turn = new Turn(first, second);
        var round = 1;

        while (first.isAlive() && second.isAlive()) {
            System.out.printf("------ Round %d ------%n", round);

            Action attack = ActionFactory.createDefaultAttackFor(turn.getAttacker());
            attack.execute(turn.getAttacker(), turn.getDefender());
            System.out.println("Status: " + first + ", " + second);

            if (!turn.getDefender().isAlive()) {
                System.out.println(turn.getDefender().getName() + " loses!");
                break;
            }

            turn = turn.next();
            round++;
        }

        System.out.println("Battle ended.");
    }

    final class Turn {
        private final Character attacker;
        private final Character defender;

        Turn(Character attacker, Character defender) {
            this.attacker = attacker;
            this.defender = defender;
        }

        Character getAttacker() { return attacker; }
        Character getDefender() { return defender; }

        Turn next() {
            return new Turn(defender, attacker);
        }
    }

}