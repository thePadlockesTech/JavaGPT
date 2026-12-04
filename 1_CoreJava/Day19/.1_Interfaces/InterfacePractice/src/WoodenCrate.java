public class WoodenCrate implements Damageable {
    private int durability;

    public WoodenCrate(int durability) {
        this.durability = durability;
    }

    @Override
    public void takeDamage(int damage) {
        durability = Math.max(0, durability - damage);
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

