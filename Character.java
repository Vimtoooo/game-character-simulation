import java.util.ArrayList;
import java.util.List;

public class Character extends Entity {

    // Class Attribute
    private final List<String> VALID_CHARACTERS = new ArrayList<>(List.of("Character", "Warrior", "Mage", "Rogue"));
    
    // Instance Attributes:
    protected final String NAME;
    protected final String CHARACTER_TYPE;
    protected int level;
    protected int maxHealth;
    protected Double health;
    protected int maxMana, mana;
    protected int strength, intelligence, agility, defense;
    ArrayList<Ability> abilities;
    
    // Constructor Methods:
    public Character(String name) { this(name, 1, "Character"); }

    public Character(String name, int level) { this(name, level, "Character"); }

    public Character(String name, String characterType) { this(name, 1, characterType); }

    public Character(String name, int level, String characterType) {
        this.NAME = name;

        if (level <= 0) throw new IllegalArgumentException("The level cannot be less or equal to zero!");
        this.level = level;

        if (!VALID_CHARACTERS.contains(characterType)) throw new IllegalArgumentException(String.format("The '%s' character is invalid!"));
        this.CHARACTER_TYPE = characterType;

        this.maxHealth = 100; this.health = 100.0;
        this.maxMana = 50; this.mana = 50;
        this.strength = 10; this.intelligence = 10; this.agility = 10; this.defense = 5;
        this.abilities = new ArrayList<>();

        if (level > 1) {
            int count = 1;
            while (count <= level) {
                this.levelUp(false);
                count++;
            }
        }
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
        this.health = Double.valueOf(this.maxHealth);
        this.mana = this.maxMana;

        return String.format("%s leveled up to level %d!", this.NAME, this.level);
    }

    public String levelUp(Boolean increaseLevel) {
        if (increaseLevel) return this.levelUp();
        
        this.level--;
        return this.levelUp();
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

    @Override
    public String stats() { return String.format("%s: %s\nHP: %d\nMana: %d\nStrength: %d\nIntelligence: %d\nAgility: %d\nDefense: %d", this.CHARACTER_TYPE, this.NAME, this.maxHealth, this.maxMana, this.strength, this.intelligence, this.agility, this.defense); }
}