package duel.ability;

import duel.character.Character;

public abstract class Ability {
    public abstract String getName();

    public double modifyOutgoingDamage(double damage) {
        return damage;
    }

    public double modifyIncomingDamage(double damage) {
        return damage;
    }

    public void onAfterReceiveDamage(Character self) {

    }

    public boolean tryActivate() {
        return Math.random() < 0.25;
    }
}