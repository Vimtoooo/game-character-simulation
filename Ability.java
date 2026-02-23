import java.lang.reflect.Field;

public class Ability {

    String name;
    int manaCost;
    int damage;

    public Ability(String name, int manaCost, int damage) {
        this.name = name;
        this.manaCost = manaCost;
        this.damage = damage;
    }

    public Double use(Character character, Character target) {
        if (!(character.mana >= this.manaCost)) {
            System.out.println(String.format("%s doesn't have enough mana to use %s", character.name, this.name));
            return 0.0;
        }

        character.mana -= this.manaCost;
        Double damage;

        if (Ability.hasIntelligence(character)) damage = this.damage + (character.intelligence * 0.5);
        else damage = Double.valueOf(this.damage);

        Double damageDealt = target.takeDamage(damage);
        System.out.println(String.format("%s used %s on %s for %.1f damage!", character.name, this.name, target.name, damageDealt));
        return damageDealt;
    }

    private static boolean hasIntelligence(Character character) {
        Field[] fields = character.getClass().getDeclaredFields();
        Boolean verifier = false;

        for (Field field : fields) {
            if (field.getName().equals("intelligence")) {
                verifier = true;
                break;
            }
        }
        return verifier;
    }
}