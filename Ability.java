import java.lang.reflect.Field;

public class Ability {

    final protected String NAME;
    final protected int MANA_COST;
    final protected int DAMAGE;

    public Ability(String name, int manaCost, int damage) {
        this.NAME = name;
        this.MANA_COST = manaCost;
        this.DAMAGE = damage;
    }

    public Double use(Character character, Character target) {
        if (!(character.mana >= this.MANA_COST)) {
            System.out.println(String.format("%s doesn't have enough mana to use %s", character.NAME, this.NAME));
            return 0.0;
        }

        character.mana -= this.MANA_COST;
        Double damage;

        if (Ability.hasIntelligence(character)) damage = this.DAMAGE + (character.intelligence * 0.5);
        else damage = Double.valueOf(this.DAMAGE);

        Double damageDealt = target.takeDamage(damage);
        System.out.println(String.format("%s used %s on %s for %.1f damage!", character.NAME, this.NAME, target.NAME, damageDealt));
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