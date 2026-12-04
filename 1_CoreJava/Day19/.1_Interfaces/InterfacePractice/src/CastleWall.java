public class CastleWall implements Damageable {
    private int durability;
    private int armor;

    public CastleWall(int durability, int armor) {
        this.durability = durability;
        this.armor = armor;
    }

    @Override
    public void takeDamage(int damage) {
        int incomingDamage = Math.max(0, damage - armor);
        durability = Math.max(0, durability - incomingDamage);
    }

    @Override
    public int getDurability() {
        return durability;
    }

    @Override
    public boolean isDestroyed() {
        return durability == 0;
    }
}
