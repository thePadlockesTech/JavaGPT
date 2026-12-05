public class CastleWall implements Damageable, Repairable {
    private int durability;
    private int armor;
    private int maxDurability;

    public CastleWall(int durability, int armor) {
        this.durability = durability;
        this.armor = armor;
        this.maxDurability = durability;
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

    @Override
    public int applyRepair(int amount) {
        if(isDestroyed() || amount < 0) return 0;
        int initialDurability = durability;
        durability = Math.min(maxDurability, durability + amount);
        return durability - initialDurability;
    }
}
