public class ManaPotion  extends Potion {
    public ManaPotion(String name, int restore) {
        super(name, restore);
    }

    @Override
    public boolean consume(Character character) {
        if (character instanceof Mage mage) {
            if (!character.isAlive() || (mage.getMana() >= mage.getMaxMana())) {
                return false;
            }
            mage.restoreMana(getRestoreAmount());
            return true;
        }
        return false;
    }
}