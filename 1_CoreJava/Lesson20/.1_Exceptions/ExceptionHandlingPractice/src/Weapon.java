public class Weapon {
    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if(damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        this.name = name;
        this.damage = damage;
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }


}
