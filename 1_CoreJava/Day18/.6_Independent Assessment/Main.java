import java.lang.reflect.Array;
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

    public static void displayInventory(Character character) {
        System.out.println(character.getName() + "'s inventory size: " +
                character.getInventory().size());
        for(Potion potion : character.getInventory()) {
            System.out.println(potion.getName() + ": " + potion.getRestoreAmount());
        }
    }

    public static void main(String[] args) {

        Rogue losse = new Rogue("Losse", 100, 25, 60);
        Mage muse = new Mage("Muse", 100, 20, 50);

        losse.takeDamage(60);
        muse.calculateAttackDamage();
        muse.calculateAttackDamage();

        ManaPotion manaPotion = new ManaPotion("Mana Potion", 30);
        HealthPotion smallHealthPotion = new HealthPotion("Small Health Potion", 25);
        HealthPotion largeHealthPotion = new HealthPotion("Large Health Potion", 50);

        losse.addItem(smallHealthPotion);
        losse.addItem(largeHealthPotion);
        losse.addItem(manaPotion);

        displayInventory(losse);

        ManaPotion smallManaPotion = new ManaPotion("Small Mana Potion", 15);

        muse.addItem(manaPotion);
        muse.addItem(smallManaPotion);
        muse.addItem(smallHealthPotion);

        displayInventory(muse);

        boolean consumed = losse.usePotion(smallHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);

        consumed = losse.usePotion(largeHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);

        consumed = losse.usePotion(manaPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);

        consumed = losse.usePotion(smallHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);

        consumed = muse.usePotion(manaPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Mana: " + muse.getMana());
        displayInventory(muse);

        consumed = muse.usePotion(smallManaPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Mana: " + muse.getMana());
        displayInventory(muse);

        consumed = muse.usePotion(smallHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + muse.getHealth());
        displayInventory(muse);

        muse.addItem(manaPotion);

        consumed = muse.usePotion(manaPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Mana: " + muse.getMana());
        displayInventory(muse);

        muse.addItem(manaPotion);

        consumed = muse.usePotion(manaPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Mana: " + muse.getMana());
        displayInventory(muse);

        losse.addItem(smallHealthPotion);
        losse.addItem(smallHealthPotion);
        losse.takeDamage(40);
        consumed = losse.usePotion(smallHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);
        losse.takeDamage(100);
        consumed = losse.usePotion(smallHealthPotion);
        System.out.println("Consumed: " + consumed);
        System.out.println("Health: " + losse.getHealth());
        displayInventory(losse);

        losse.getInventory().clear();
        displayInventory(losse);
    }
}

