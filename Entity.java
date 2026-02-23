public abstract class Entity {

    public abstract String levelUp();

    public abstract Double attack(Character target);

    public abstract Double useAbility(int abilityIndex, Character target);

    public abstract Double takeDamage(Double amount);

    public abstract Boolean isAlive();

    public abstract void learnAbility(Ability ability);

    public abstract String stats();
}