public abstract class Potion {
    private String name;
    private int restoreAmount;

    public Potion(String potionName, int potionRestoreAmount) {
        name = potionName;
        restoreAmount = potionRestoreAmount;
    }

    public String getName() { return name; }
    public int getRestoreAmount() { return restoreAmount;}

    public abstract boolean consume(Character character);
}
