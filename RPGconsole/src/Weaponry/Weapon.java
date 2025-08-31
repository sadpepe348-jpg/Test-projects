package Weaponry;

import java.sql.SQLOutput;

public abstract class Weapon {
    private String name;
    private int damage;
    public Weapon(String name, int damage)
    {
        this.name = name;
        this.damage = damage;
    }
    public int giveDamage()
    {
        return damage;
    }
}
