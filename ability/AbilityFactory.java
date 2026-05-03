package duel.ability;

public class AbilityFactory {

    private AbilityFactory() {}

    public static Ability createRandom() {
        return switch ((int) (Math.random() * 3)) {
            case 0  -> new DamageReductionAbility();
            case 1  -> new PowerStrikeAbility();
            default -> new SecondWindAbility();
        };
    }
}