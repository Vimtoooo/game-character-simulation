public class Main {
    public static void main(String[] args) {
        // --- Phase 1: Character Setup ---
        System.out.println("=== PHASE 1: SETUP ===");
        Warrior hero = new Warrior("Billy", 5);
        Mage mage = new Mage("Harry", 5);
        Rogue rogue = new Rogue("Berry", 5);
        
        Character goblin = new Character("Bozo", 3);
        Character boss = new Character("De Voe", 15);

        // Create Abilities
        Ability fireball = new Ability("Fireball", 10, 25);
        Ability slash = new Ability("Heavy Slash", 5, 15);
        Ability backstab = new Ability("Backstab", 15, 30);

        // --- Phase 2: Training Simulation ---
        simulateTraining(hero, slash);
        simulateTraining(mage, fireball);
        simulateTraining(rogue, backstab);

        // --- Phase 3: 1v1 Duel Simulation ---
        simulateDuel(hero, goblin);

        // --- Phase 4: Boss Raid Simulation ---
        // We create a fresh party for the boss raid to ensure they have full health/mana
        System.out.println("\n... Gathering a fresh party for the Boss Raid ...");
        Warrior tank = new Warrior("Tanker", 10);
        Mage dps = new Mage("Blaster", 10);
        Rogue scout = new Rogue("Sneaky", 10);
        
        tank.learnAbility(slash);
        dps.learnAbility(fireball);
        
        simulateBossBattle(new Character[]{tank, dps, scout}, boss);
    }

    public static void simulateTraining(Character character, Ability ability) {
        System.out.println("\n--- Training Simulation: " + character.NAME + " ---");
        character.levelUp();
        try {
            character.learnAbility(ability);
            System.out.println(character.NAME + " learned " + ability.NAME + "!");
        } catch (Exception e) {
            System.out.println("Training failed: " + e.getMessage());
        }
        System.out.println("New Stats: HP " + character.health + " | Mana " + character.mana);
    }

    public static void simulateDuel(Character c1, Character c2) {
        System.out.println("\n=== DUEL START: " + c1.NAME + " vs " + c2.NAME + " ===");
        int round = 1;
        while (c1.isAlive() && c2.isAlive()) {
            System.out.println("Round " + round);
            c1.attack(c2);
            if (c2.isAlive()) {
                c2.attack(c1);
            }
            round++;
        }
        System.out.println("Winner: " + (c1.isAlive() ? c1.NAME : c2.NAME));
    }

    public static void simulateBossBattle(Character[] party, Character boss) {
        System.out.println("\n=== BOSS BATTLE START: Party vs " + boss.NAME + " ===");
        
        while (boss.isAlive()) {
            boolean partyAlive = false;
            
            // Party Turn
            for (Character member : party) {
                if (member.isAlive()) {
                    partyAlive = true;
                    // Use ability if available and enough mana, otherwise attack
                    if (!member.abilities.isEmpty() && member.mana >= member.abilities.get(0).MANA_COST) {
                        member.useAbility(0, boss);
                    } else {
                        member.attack(boss);
                    }
                }
            }
            if (!partyAlive) { System.out.println("The party has been defeated!"); return; }
            if (!boss.isAlive()) { System.out.println("The boss " + boss.NAME + " has been defeated!"); return; }

            // Boss Turn: Attacks the first living member found
            for (Character member : party) {
                if (member.isAlive()) {
                    boss.attack(member);
                    break; // Boss attacks once per turn
                }
            }
        }
    }
}