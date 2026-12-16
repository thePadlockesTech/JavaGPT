public class Character {
    private String name;
    private int baseAttack;
    private Weapon weapon;

    public Character(String characterName, int characterBaseAttack) {
        name = characterName;
        baseAttack = characterBaseAttack;
    }

    public void equip(Weapon equippedWeapon) {
        weapon = equippedWeapon;
    }

    public int calculateTotalAttack() {
        if (weapon != null) {
            return weapon.getDamage() + baseAttack;
        }
        else {
            return baseAttack;
        }
    }
}
