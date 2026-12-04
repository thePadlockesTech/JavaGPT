public class Main {
    public static void applyDamage(Damageable target, int damage) {
        target.takeDamage(damage);
        System.out.println("Durability: " + target.getDurability());
        System.out.println(target.isDestroyed() ? "Destroyed" : "Not Destroyed");
    }

    public static void main(String[] args) {
        Damageable woodenCrate = new WoodenCrate(50);
        Damageable castleWall = new CastleWall(100, 10);

        applyDamage(woodenCrate, 20);
        applyDamage(castleWall, 20);
        applyDamage(castleWall, 5);
        applyDamage(woodenCrate, 40);
        applyDamage(castleWall, 50);
        applyDamage(castleWall, 100);

    }
}
