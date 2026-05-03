package duel;

import duel.character.Character;

public class Game {

    private final Character char1;
    private final Character char2;
    private final Combat combat;

    public Game(Character char1, Character char2) {
        this.char1  = char1;
        this.char2  = char2;
        this.combat = new Combat();
    }

    public void run() {
        System.out.println(char1);
        System.out.println(char2);

        Character first  = Math.random() < 0.5 ? char1 : char2;
        Character second = (first == char1) ? char2 : char1;

        int round = 1;

        while (char1.isAlive() && char2.isAlive()) {
            System.out.println("\nRound " + round + ":");
            combat.executeTurn(first, second);
            if (!second.isAlive()) break;
            combat.executeTurn(second, first);
            round++;
        }

        Character winner = char1.isAlive() ? char1 : char2;
        System.out.println("\n" + winner.getName() + " won!");
    }
}