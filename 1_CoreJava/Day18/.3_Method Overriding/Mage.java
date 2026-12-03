public class Mage extends Character {
    private int mana;
    private int maxMana;

    public Mage(String name, int health, int attackPower, int mana) {
        super(name, health, attackPower);
        this.mana = mana;
        this.maxMana = mana;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void restoreMana(int amount) {
        mana = Math.min(maxMana, mana + amount);
    }
}
