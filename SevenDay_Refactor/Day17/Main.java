public class Main {
    public static int calculateDamage(int health, int damage) {
        return Math.max(0, health - damage);
    }

    public static boolean isCharacterAlive(int health) {
        return health > 0;
    }

    public static void displayCharacterInfo(String name, int health, int attackPower, boolean status) {
        System.out.println("Name: " + name +
                "\nHealth: " + health +
                "\nAttack Power: " + attackPower);
        System.out.println("Status: " + (status ? "Alive" : "Dead"));
    }

    public static void main(String[] args) {
        String name = "Losse";
        int health = 100;
        int attackPower = 25;
        boolean isAlive = true;

        int damage = 35;

        health = calculateDamage(health, damage);
        isAlive = isCharacterAlive(health);
        displayCharacterInfo(name, health, attackPower, isAlive);

    }
}

/*Things to use:
* Math.max(0, health - damage)
* if(isAlive)
* System.out.println("Status: " + (isAlive ? "Alive" : "Dead"));*/