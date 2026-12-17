public class HealthPotion extends Potion {
    public HealthPotion(String name, int restore) {
        super(name, restore);
    }

    @Override
    public boolean consume(Character character) {
        if(!character.isAlive() || character.getHealth() >= character.getMaxHealth())
            return false;
        else {
            character.heal(getRestoreAmount());
            return true;
        }
    }
}
