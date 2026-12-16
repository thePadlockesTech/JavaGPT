public class Weapon extends Item {
    private String name;
    private int damage;

    public Weapon(String weaponName, int weaponDamage) {
        name = weaponName;
        damage = weaponDamage;
    }

    public int getDamage() {
        return damage;
    }
    public String getName() { return name; }
}
