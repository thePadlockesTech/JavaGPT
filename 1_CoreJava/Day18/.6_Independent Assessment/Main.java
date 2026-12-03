import java.util.ArrayList;

public class Main {
    public static void displayCharacters(ArrayList<Character> characters) {
        for(Character character : characters) {
            System.out.println("Name: " + character.getName());
            System.out.println("Character Type: " + character.getCharacterType());
            System.out.println("HP: " + character.getHealth() + "/" + character.getMaxHealth());
            System.out.println("Attack Power: " + character.getAttackPower());
            System.out.println("Status: " + (character.isAlive() ? "Alive\n" : "Dead\n"));
        }
    }

    public static void attack(Character attacker, Character target) {
        if(!attacker.isAlive()) {
            System.out.println(attacker.getName() + " is too dead to fight!\n");
            return;
        }

        if(!target.isAlive()) {
            System.out.println("You can't kill " + target.getName() + " twice!\n");
            return;
        }

        int initialHealth = target.getHealth();
        int incomingDamage = attacker.calculateAttackDamage();
        target.takeDamage(incomingDamage);
        int totalDamage = initialHealth - target.getHealth();

        System.out.println(attacker.getName() + " attacked " + target.getName() + " for " + totalDamage + " damage!\n" +
                target.getName() + " now has " + target.getHealth() + " HP!");
    }

    public static void main(String[] args) {

        ArrayList<Character> characters = new ArrayList<>();
        Rogue losse = new Rogue("Losse", 90, 25, 60);
        Mage muse = new Mage("Muse", 80, 20, 100);
        characters.add(losse);
        characters.add(new Warrior("Rubbe", 150, 30, 10));
        characters.add(muse);
        characters.add(new Monster("Hemogobin", 60, 15));

        //displayCharacters(characters);

        /*Combat Scenario
        attack(characters.get(0), characters.get(1));
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        attack(characters.get(1), characters.get(0));
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        attack(characters.get(0), characters.get(1));
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        losse.restoreEnergy(10);
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        attack(characters.get(0), characters.get(1));
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        attack(characters.get(0), characters.get(1));
        System.out.println(losse.getName() + " SP: " + losse.getEnergy() + "/" + losse.getMaxEnergy());
        */

        //Fresh Rogue
        Rogue chain = new Rogue("Chain", 95, 25, 60);
        chain.restoreEnergy(30);
        System.out.println(chain.getName() + " SP: " + chain.getEnergy() + "/" + chain.getMaxEnergy());

        //Rogue vs Warrior
        Warrior link = new Warrior("Link", 215, 30, 10);
        attack(chain, link);
        System.out.println(chain.getName() + " SP: " + chain.getEnergy() + "/" + chain.getMaxEnergy());
        attack(chain, link);
        System.out.println(chain.getName() + " SP: " + chain.getEnergy() + "/" + chain.getMaxEnergy());
        attack(chain, link);
        System.out.println(chain.getName() + " SP: " + chain.getEnergy() + "/" + chain.getMaxEnergy());
        attack(chain, link);
        System.out.println(chain.getName() + " SP: " + chain.getEnergy() + "/" + chain.getMaxEnergy());



        //displayCharacters(characters);



    }
}

