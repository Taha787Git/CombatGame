package hod.combat;

import hod.core.Character;

public interface Action {
    String getName();

    void execute(Character actor, Character target);
}