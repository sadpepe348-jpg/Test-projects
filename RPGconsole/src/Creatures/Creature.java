package Creatures;

public class Creature {
    private String name;
    private int maxHp;
    private int currentHp;
    public Creature(String name, int hp)
    {

        maxHp = hp;
        this.name = name;
        this.currentHp = maxHp;
    }
    public int getHp()
    {
        System.out.println("Хп " + name + " " + currentHp);
        return currentHp;
    }
    public void takeDamage(int damage) {
        currentHp -= damage;
    }
    public void giveDamage() {}

}
