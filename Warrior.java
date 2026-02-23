public class Warrior extends Character {

    public Warrior(String name) { this(name, 1); }

    public Warrior(String name, int level) {
        super(name, level, "Warrior");
        this.maxHealth = 150; this.health = 150.0;
        this.maxMana = 30; this.mana = 30;
        this.strength = 15;
        this.intelligence = 5;
        this.defense = 8;
    }

    @Override
    public String levelUp() {
        String resultString = super.levelUp();

        this.strength += 2;
        this.health += 10;
        this.health = Double.valueOf(this.maxHealth);

        return resultString;
    }

    @Override
    public Double attack(Character target) {
        Double damage = this.strength * 1.2;
        Double damageDealt = target.takeDamage(damage);

        System.out.println(String.format("%s attacks %s for %.1f damage", this.NAME, target.NAME, damageDealt));
        return damageDealt;
    }
}