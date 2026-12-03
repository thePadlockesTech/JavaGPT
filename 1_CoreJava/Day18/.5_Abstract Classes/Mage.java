public class Mage extends Character {
    private int mana;
    private int maxMana;

    @Override
    public String getCharacterType() {
        return "Mage";
    }

    @Override
    public int calculateAttackDamage() {
        int spellCost = 25;
        int effectiveAttack = getAttackPower();
        if(mana >= spellCost) {
            effectiveAttack *= 2;
            mana -= spellCost;
        }
        return effectiveAttack;
    }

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
