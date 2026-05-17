package hod.app;

import hod.combat.Battle;
import hod.core.AttackPotion;
import hod.core.Character;
import hod.core.LifePotion;
import hod.core.stats.BaseStats;

public class HoDDemo {

    public static void main(String[] args) {
        BaseStats warriorStats = new BaseStats(40, 10, 5, 3);
        BaseStats rogueStats = new BaseStats(30, 8, 3, 6);

        Character warrior = new Character("Thorin", warriorStats);
        Character rogue = new Character("Lira", rogueStats);

        System.out.println("Before potions:");
        System.out.println("  " + warrior.getFullInformation());
        System.out.println("  " + rogue.getFullInformation());

        // Decorators stack: each potion wraps the previous StatsProvider
        rogue.drink(new LifePotion());
        rogue.drink(new LifePotion());
        rogue.drink(new AttackPotion());
        warrior.drink(new LifePotion());

        System.out.println("\nAfter potions:");
        System.out.println("  " + warrior.getFullInformation());
        System.out.println("  " + rogue.getFullInformation());
        System.out.println();

        Battle battle = new Battle(warrior, rogue);
        battle.fight();
    }
}
