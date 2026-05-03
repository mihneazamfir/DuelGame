package duel.ability;

public class PowerStrikeAbility extends Ability {

    @Override
    public String getName() {
        return "Power Strike";
    }

    @Override
    public double modifyOutgoingDamage(double damage) {
        return damage * 1.5;
    }
}