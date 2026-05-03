package duel.ability;

import duel.character.Character;

public class SecondWindAbility extends Ability {

    @Override
    public String getName() {
        return "Second Wind";
    }

    @Override
    public void onAfterReceiveDamage(Character self) {
        if (self.getHealth() < 30) {
            self.heal(5);
            System.out.println(self.getName() + " activates Second Wind and heals for " + 5 + " HP!");
        }
    }
}