package hod.core;

import hod.core.stats.BaseStats;
import hod.core.stats.Stats;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Character {

    private final String name;
    private final Stats baseStats;
    private Stats effectiveStats;
    private final List<Potion> potions = new ArrayList<>();

    private int currentHp;

    public Character(String name, Stats baseStats) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(baseStats, "Base stats cannot be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
        this.baseStats = baseStats;
        this.effectiveStats = baseStats;
        this.currentHp = baseStats.maxHp();
    }

    public String getName() {
        return name;
    }

    public Stats getStats() {
        return effectiveStats;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        currentHp = Math.max(0, currentHp - amount);
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Heal amount cannot be negative");
        }
        currentHp = Math.min(effectiveStats.maxHp(), currentHp + amount);
    }


    public void drink(Potion potion) {
        potions.add(potion);
        redecorateStats();
    }

    public void removePotion(Potion potion) {
        potions.remove(potion);
        redecorateStats();
    }

    public List<Potion> getPotions() {
        return Collections.unmodifiableList(potions);
    }



    private void redecorateStats() {
        this.effectiveStats = this.baseStats;

        for (Potion potion : potions) {
            this.effectiveStats = potion.decorate(this.effectiveStats);
        }

    }

    @Override
    public String toString() {
        return name + " [HP=" + currentHp + "/" + getStats().maxHp() + "]";
    }


    public String getFullInformation() {
        Stats stats = getStats();
        return String.format("%s (HP: %d/%d, ATT: %d, DEF: %d, SP: %d)",
                name,
                currentHp,
                stats.maxHp(),
                stats.attack(),
                stats.defense(),
                stats.speed()
        );
    }
}