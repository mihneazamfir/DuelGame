package duel;

import duel.character.Character;

public class Combat {

    public void executeTurn(Character attacker, Character defender) {
        System.out.println(attacker.getName() + " attacks");
        double outgoingDamage = attacker.computeAttackDamage();
        defender.takeDamage(outgoingDamage);
    }
}