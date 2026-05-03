package duel;

import duel.character.Character;
import duel.character.CharacterFactory;

public class Main {

    public static void main(String[] args) {
        Character c1 = CharacterFactory.create("Character 1");
        Character c2 = CharacterFactory.create("Character 2");
        new Game(c1, c2).run();
    }
}