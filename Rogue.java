public class Rogue extends Character {

    public Rogue(String name) { this(name, 1); }

    public Rogue(String name, int level) {
        super(name, level, "Rogue");
        this.maxHealth = 100; this.health = 100.0;
        this.maxMana = 60; this.mana = 60;
        this.strength = 12;
        this.intelligence = 8;
        this.agility = 18;
        this.defense = 4;
    }

    @Override
    public String levelUp() {
        String resultString = super.levelUp();

        this.agility += 2;
        this.maxHealth += 5;
        this.health = Double.valueOf(this.maxHealth);

        return resultString;
    }

    @Override
    public Double attack(Character target) {
        Double damage = this.strength * 0.5 + this.agility * 0.7;
        Double damageDealt = target.takeDamage(damage);

        System.out.println(String.format("%s attacks %s for %.1f damage", this.NAME, target.NAME, damageDealt));
        return damageDealt;
    }
}