public class Consumable extends Item {
    private String name;
    private int restore;

    public Consumable(String consumableName, int consumableRestore) {
        name = consumableName;
        restore = consumableRestore;
    }

    public int getRestore() { return restore; }
}
