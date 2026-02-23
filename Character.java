import java.util.ArrayList;

public class Character {
    
    // Instance Attributes:
    String name;
    int level;
    Double maxHealth, health;
    int maxMana, mana;
    int strength, intelligence, agility, defense;
    ArrayList<Ability> abilities;
    
    // Constructor Method:
    public Character(String name) { this(name, 1); }

    public Character(String name, int level) {
        this.name = name;
        this.level = level;
        this.maxHealth = 100.0; this.health = 100.0;
        this.maxMana = 50; this.mana = 50;
        this.strength = 10; this.intelligence = 10; this.agility = 10; this.defense = 5;
        this.abilities = new ArrayList<>();
    }

    public String levelUp() {
        this.level += 1;
        this.maxHealth += 10;
        this.maxMana += 5;
        this.strength += 1;
        this.intelligence += 1;
        this.agility += 1;
        this.defense += 1;
        this.health = this.maxHealth;
        this.mana = this.maxMana;

        return String.format("%s leveled up to level %d!", this.name, this.level);
    }

    public Double attack(Character target) {
        Double damage = this.strength * 0.8;
        Double damageDealt = target.takeDamage(damage);

        System.out.println(String.format("%s attacks %s for %.1f damage", this.name, target.name, damageDealt));
        return damageDealt;
    }

    public Double useAbility(int abilityIndex, Character target) {
        if (!(abilityIndex >= 0 && abilityIndex < this.abilities.size())) return 0.0;

        Ability ability = this.abilities.get(abilityIndex);
        return ability.use(this, target);
    }

    public Double takeDamage(Double amount) {
        Double effectiveDamage = Math.max(1.0, amount - this.defense * 0.5);
        this.health = Math.max(0, this.health - effectiveDamage);
        return effectiveDamage;
    }

    public Boolean isAlive() { return this.health > 0; }

    public void learnAbility(Ability ability) { this.abilities.add(ability); }
}