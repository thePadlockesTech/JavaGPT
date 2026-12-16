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
        Rogue losse = new Rogue("Losse", 180, 25, 60);
        Mage muse = new Mage("Muse", 100, 20, 25);
        characters.add(losse);
        characters.add(new Warrior("Rubbe", 250, 30, 10));
        characters.add(muse);
        characters.add(new Monster("Hemogobin", 300, 15));

        Weapon ironSword = new Weapon("Iron Sword", 50);
        Weapon ironDagger = new Weapon("Iron Dagger", 35);
        Weapon crystalStaff = new Weapon("Crystal Staff", 20);

        System.out.println(characters.get(1).getName() + " has: " + characters.get(1).getAttackPower() + " attack power!");
        attack(characters.get(1), characters.get(3));
        characters.get(1).equip(ironSword);
        System.out.println(characters.get(1).getName() + " has: " + characters.get(1).getAttackPower() + " attack power!");
        attack(characters.get(1), characters.get(3));

        characters.get(2).equip(crystalStaff);
        System.out.println(characters.get(2).getName() + " has: " + characters.get(2).getAttackPower() + " attack power!");
        attack(characters.get(2), characters.get(3));
        System.out.println(characters.get(2).getName() + " has: " + characters.get(2).getAttackPower() + " attack power!");
        attack(characters.get(2), characters.get(3));

        characters.get(0).equip(ironDagger);
        System.out.println(characters.get(0).getName() + " has: " + characters.get(0).getAttackPower() + " attack power!");
        attack(characters.get(0), characters.get(1));

        characters.get(1).equip(ironDagger);
        System.out.println(characters.get(1).getName() + " has: " + characters.get(1).getAttackPower() + " attack power!");
        attack(characters.get(1), characters.get(0));
        characters.get(1).equip(null);
        System.out.println(characters.get(1).getName() + " has: " + characters.get(1).getAttackPower() + " attack power!");
        attack(characters.get(1), characters.get(0));


        System.out.println(muse.getName() + " has: " +
                muse.getMana() + " mana!");

        System.out.println(losse.getName() + " has: " +
                losse.getEnergy() + " energy!");

    }
}

