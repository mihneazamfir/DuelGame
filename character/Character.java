package duel.character;

import duel.ability.Ability;

public class Character {

    private final String name;
    private int health;
    private final int attackPower;
    private final int defensePower;
    private final Ability ability;

    public Character(String name, int health, int attackPower, int defensePower, Ability ability) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.defensePower = defensePower;
        this.ability = ability;
    }

    public double computeAttackDamage() {
        double damage = attackPower;

        if (ability.tryActivate()) {
            double modified = ability.modifyOutgoingDamage(damage);
            if (modified != damage) {
                System.out.println(name + " activates " + ability.getName() + "!");
                damage = modified;
            }
        }

        return damage;
    }

    public void takeDamage(double rawDamage) {
        double afterDefense = Math.max(0, rawDamage - defensePower);

        if (ability.tryActivate()) {
            double modified = ability.modifyIncomingDamage(afterDefense);
            if (modified != afterDefense) {
                System.out.println(name + " activates " + ability.getName() + "!");
                afterDefense = modified;
            }
        }

        int finalDamage = (int) Math.round(afterDefense);
        health = Math.max(0, health - finalDamage);
        System.out.println(name + " has " + health + " health");

        ability.onAfterReceiveDamage(this);
    }

    public void heal(int amount) {
        health = Math.min(100, health + amount);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getDefensePower() {
        return defensePower;
    }

    public Ability getAbility() {
        return ability;
    }

    @Override
    public String toString() {
        return String.format("%s: attack = %d, defense = %d, ability = %s",
                name, attackPower, defensePower, ability.getName());
    }
}