import java.util.ArrayList;

public class Main {
    public static void displayCharacters(ArrayList<Character> characters) {
        for(Character character : characters) {
            System.out.println("Name: " + character.getName());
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
        int incomingDamage = attacker.getAttackPower();
        target.takeDamage(incomingDamage);
        int totalDamage = initialHealth - target.getHealth();

        System.out.println(attacker.getName() + " attacked " + target.getName() + " for " + totalDamage + " damage!\n" +
                target.getName() + " now has " + target.getHealth() + " HP!\n");
    }

    public static void main(String[] args) {

        ArrayList<Character> characters = new ArrayList<>();
        characters.add(new Warrior("Losse", 150, 30, 10));
        characters.add(new Mage("Muse", 80, 20, 100));
        characters.add(new Character("Hemogobin", 60, 15));

        displayCharacters(characters);

        attack(characters.get(2), characters.get(0));
        attack(characters.get(1), characters.get(0));
        attack(characters.get(0), characters.get(2));
        attack(characters.get(2), characters.get(1));
        attack(characters.get(0), characters.get(2));
        attack(characters.get(2), characters.get(0));
        attack(characters.get(1), characters.get(0));

        displayCharacters(characters);



    }
}

