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
        int damage = attacker.getAttackPower();
        target.takeDamage(damage);

        System.out.println(attacker.getName() + " attacked " + target.getName() + " for " + damage + " damage!\n" +
                target.getName() + " now has " + target.getHealth() + " HP!\n");
    }

    public static void main(String[] args) {

       Warrior losse = new Warrior("Losse", 150, 30, 10);
       Mage muse = new Mage("Muse", 80, 20, 100);


        System.out.println("Name: " + losse.getName() +
                "\nHP: " + losse.getHealth() + "/" + losse.getMaxHealth() +
                "\nAttack Power: " + losse.getAttackPower() +
                "\nArmor: " + losse.getArmor() + "\n"
        );

        System.out.println("Name: " + muse.getName() +
                "\nHP: " + muse.getHealth() + "/" + muse.getMaxHealth() +
                "\nAttack Power: " + muse.getAttackPower() +
                "\nMana: " + muse.getMana() + "/" + muse.getMaxMana() + "\n"
        );

        losse.takeDamage(40);
        System.out.println(losse.getName() + " HP: " + losse.getHealth() + "/" + losse.getMaxHealth());
        losse.takeDamage(5);
        System.out.println(losse.getName() + " HP: " + losse.getHealth() + "/" + losse.getMaxHealth());
        muse.takeDamage(40);
        System.out.println(muse.getName() + " HP: " + muse.getHealth() + "/" + muse.getMaxHealth());
        losse.heal(15);
        System.out.println(losse.getName() + " HP: " + losse.getHealth() + "/" + losse.getMaxHealth());
        muse.restoreMana(25);
        System.out.println(muse.getName() + " MP: " + muse.getMana() + "/" + muse.getMaxMana());
        losse.takeDamage(200);
        System.out.println(losse.getName() + " HP: " + losse.getHealth() + "/" + losse.getMaxHealth());

        System.out.println("After damage and healing: \n" +
                losse.getName() + " HP: " + losse.getHealth() + "/" + losse.getMaxHealth() + "\n" +
                muse.getName() + " HP: " + muse.getHealth() + "/" + muse.getMaxHealth() + "\n");
    }
}

/*
Test 1: 70
Test 2: 70
Test 3: 40
Test 4: 85
Test 5: 100
Test 6: 0
 */