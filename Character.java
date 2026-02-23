import java.util.ArrayList;

public class Character extends Entity {
    
    // Instance Attributes:
    protected final String NAME;
    protected int level;
    protected Double maxHealth, health;
    protected int maxMana, mana;
    protected int strength, intelligence, agility, defense;
    ArrayList<Ability> abilities;
    
    // Constructor Method:
    public Character(String name) { this(name, 1); }

    public Character(String name, int level) {
        this.NAME = name;
        this.level = level;
        this.maxHealth = 100.0; this.health = 100.0;
        this.maxMana = 50; this.mana = 50;
        this.strength = 10; this.intelligence = 10; this.agility = 10; this.defense = 5;
        this.abilities = new ArrayList<>();
    }

    @Override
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

        return String.format("%s leveled up to level %d!", this.NAME, this.level);
    }

    @Override
    public Double attack(Character target) {
        Double damage = this.strength * 0.8;
        Double damageDealt = target.takeDamage(damage);

        System.out.println(String.format("%s attacks %s for %.1f damage", this.NAME, target.NAME, damageDealt));
        return damageDealt;
    }

    @Override
    public Double useAbility(int abilityIndex, Character target) {
        if (!(abilityIndex >= 0 && abilityIndex < this.abilities.size())) return 0.0;

        Ability ability = this.abilities.get(abilityIndex);
        return ability.use(this, target);
    }

    @Override
    public Double takeDamage(Double amount) {
        Double effectiveDamage = Math.max(1.0, amount - this.defense * 0.5);
        this.health = Math.max(0, this.health - effectiveDamage);
        return effectiveDamage;
    }

    @Override
    public Boolean isAlive() { return this.health > 0; }

    @Override
    public void learnAbility(Ability ability) {
        if (this.abilities.contains(ability)) throw new IllegalArgumentException("This ability has already been learned!");
        this.abilities.add(ability);
    }
}