public class Monster extends Character {

    @Override
    public String getCharacterType() {
        return "Monster";
    }

    @Override
    public int calculateAttackDamage() {
        return getAttackPower();
    }

    public Monster(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }
}
