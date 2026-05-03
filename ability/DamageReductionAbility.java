package duel.ability;

public class DamageReductionAbility extends Ability {

    @Override
    public String getName() {
        return "Damage Reduction";
    }

    @Override
    public double modifyIncomingDamage(double damage) {
        return damage * 0.5;
    }
}