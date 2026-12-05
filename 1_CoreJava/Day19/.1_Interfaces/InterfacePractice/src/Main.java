public class Main {
    public static void applyDamage(Damageable target, int damage) {
        target.takeDamage(damage);
        System.out.println("Durability: " + target.getDurability());
        System.out.println(target.isDestroyed() ? "Destroyed" : "Not Destroyed");
    }

    public static void repair(Repairable target, int amount) {
        int incomingRepairAmount = target.applyRepair(amount);
        System.out.println(incomingRepairAmount + " durability repaired!");
    }

    public static void main(String[] args) {
        Damageable woodenCrate = new WoodenCrate(50);
        CastleWall castleWall = new CastleWall(100, 10);
        CastleWall castleWall2 = new CastleWall(100, 10);


        /*
        * TESTS:
        * 1. Make sure it prints the right durability repaired amount
        * 2. Don't go over the maxDurability
        * 3. No negative repair
        * 4. Can't repair if destroyed*/


        System.out.println("Durability: " + castleWall.getDurability());
        applyDamage(castleWall, 110);
        System.out.println("Durability: " + castleWall.getDurability());
        repair(castleWall, 20);
        System.out.println("Durability: " + castleWall.getDurability());

        System.out.println("Durability: " + castleWall2.getDurability());
        applyDamage(castleWall2, 20);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 9);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 20);
        System.out.println("Durability: " + castleWall2.getDurability());
        applyDamage(castleWall2, 20);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 10);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 0);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 10);
        System.out.println("Durability: " + castleWall2.getDurability());
        repair(castleWall2, 20);
        System.out.println("Durability: " + castleWall2.getDurability());

        applyDamage(woodenCrate, 20);
        System.out.println("Durability: " + woodenCrate.getDurability());





    }
}
