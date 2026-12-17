import java.util.ArrayList;

public abstract class Character {
    private String name;
    private int health;
    private int maxHealth;
    private int attackPower;

    private Weapon weapon;
    private ArrayList<Potion> potionInventory = new ArrayList<>();

    public abstract String getCharacterType();
    public abstract int calculateAttackDamage();

    public Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void equip(Weapon equippedWeapon) {
        weapon = equippedWeapon;
    }

    public void addItem(Potion potion) {
        potionInventory.add(potion);
    }

    public ArrayList<Potion> getInventory() {
        return new ArrayList<>(potionInventory);
    }

    public boolean usePotion(Potion potion) {
        if(potionInventory.contains(potion)) {
            boolean consumed = potion.consume(this);
            if(consumed) {
                potionInventory.remove(potion);
                return true;
            }
            return false;
        }
        return false;
    }

    public int getAttackPower() {
        if(weapon != null) {
            return attackPower + weapon.getDamage();
        }
        return attackPower;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public void heal(int amount) {
        health = Math.min(health + amount, maxHealth);
    }

}
