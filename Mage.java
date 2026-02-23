public class Mage extends Character {

    public Mage(String name) { this(name, 1); }

    public Mage(String name, int level) {
        super(name, level, "Mage");
        this.maxHealth = 80; this.health = 80.0;
        this.maxMana = 150; this.mana = 150;
        this.strength = 5;
        this.intelligence = 20;
        this.defense = 3;
    }

    @Override
    public String levelUp() {
        String resultString = super.levelUp();

        this.intelligence += 2;
        this.maxMana += 15;
        this.maxHealth += 2;
        this.mana = this.maxMana;
        this.health = Double.valueOf(this.maxHealth);

        return resultString;
    }

    @Override
    public Double attack(Character target) {
        Double damage = this.intelligence * 0.4;
        Double damageDealt = target.takeDamage(damage);

        System.out.println(String.format("%s attacks %s for %.1f damage", this.NAME, target.NAME, damageDealt));
        int manaRegen = 5;
        this.mana = Math.min(this.maxMana, this.mana + manaRegen);

        return damageDealt;
    }
}