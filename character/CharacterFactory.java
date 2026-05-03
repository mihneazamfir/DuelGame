package duel.character;

import duel.ability.AbilityFactory;

public class CharacterFactory {

    private CharacterFactory() {}

    public static Character create(String name) {
        int attack  = 15  + (int) (Math.random() * (20  - 15  + 1));
        int defense = 10 + (int) (Math.random() * (15 - 10 + 1));
        return new Character(name, 100, attack, defense, AbilityFactory.createRandom());
    }
}