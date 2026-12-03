public class Rogue extends Character{
    private int energy;
    private int maxEnergy;

    public Rogue(String name, int health, int attackPower, int energy) {
        super(name, health, attackPower);
        this.energy = energy;
        this.maxEnergy = energy;
    }

    @Override
    public String getCharacterType() {
        return "Rogue";
    }

    @Override
    public int calculateAttackDamage() {
        int specialAttackCost = 20;
        int effectiveDamage = getAttackPower();
        if(energy >= specialAttackCost) {
            effectiveDamage *= 3;
            energy -= specialAttackCost;
        }
        return effectiveDamage;
    }

    public void restoreEnergy(int amount) {
        energy = Math.min(maxEnergy, energy + amount);
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }
}
