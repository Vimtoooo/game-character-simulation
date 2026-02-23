public class Main {
    public static void main(String[] args) {
        // Enemies Category
        Character enemy1 = new Character("Bozo", 1);
        Character enemy2 = new Character("Bowser", 5);
        Character enemy3 = new Character("De Voe", 10);

        // Hero Category
        Warrior hero1 = new Warrior("Billy");
        Mage hero2 = new Mage("Harry", 3);
        Rogue hero3 = new Rogue("Berry", 15);

        // Abilities Category
        Ability ability1 = new Ability("Rock Wind", 3, 2);
        Ability ability2 = new Ability("Frost Byte", 10, 6);
        Ability ability3 = new Ability("Windshield Wiper", 20, 14);
        Ability ability4 = new Ability("Dragon Ball", 50, 33);

        // Battle 1:
        System.out.println(hero3.stats());
    }
}