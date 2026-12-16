void main() {
    Character losse = new Character("Losse", 35);
    Weapon ironDagger = new Weapon("Iron Dagger", 20);
    Weapon steelDagger = new Weapon("Steel Dagger", 30);
    Weapon crystalDagger = new Weapon("Crystal Dagger", 40);

    //Get Character name and damage
    System.out.println("Losse does " + losse.calculateTotalAttack() + " damage!");

    losse.equip(ironDagger);
    System.out.println("Losse does " + losse.calculateTotalAttack() + " damage!");

    losse.equip(steelDagger);
    System.out.println("Losse does " + losse.calculateTotalAttack() + " damage!");

    losse.equip(crystalDagger);
    System.out.println("Losse does " + losse.calculateTotalAttack() + " damage!");

    losse.equip(null);
    System.out.println("Losse does " + losse.calculateTotalAttack() + " damage!");
}
