public class Warrior extends Character {
    private int armor;

    @Override
    public String getCharacterType() {
        return "Warrior";
    }

    @Override
    public int calculateAttackDamage() {
        return getAttackPower();
    }

    public Warrior(String name, int health, int attackPower, int armor) {
        super(name, health, attackPower);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public void takeDamage(int damage) {
        int effectiveDamage = Math.max(0, damage - armor);
        super.takeDamage(effectiveDamage);
    }
}
