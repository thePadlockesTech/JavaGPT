import java.rmi.AccessException;
import java.util.ArrayList;

void main() {
    /*Imagine the functions being uncommented one at a time.
    arithmeticError();
    invalidReference();
    invalidCollectionAccess();
    */
    ArrayList<String> characterData = new ArrayList<>();

    characterData.add("100");
    characterData.add("Goblin");
    characterData.add("75");

    int health = retrieveCharacterHealth(characterData, 3);
    System.out.println("Health: " + health);

}

void arithmeticError() {
    int health = 100;
    int divisor = 0;

    System.out.println(health / divisor);
    System.out.println("Program completed.");
}

void invalidReference()
{
    String characterName = null;
    System.out.println(characterName.length());
    System.out.println("Program completed.");
}

void invalidCollectionAccess() {
    ArrayList<String> inventory = new ArrayList<>();

    inventory.add("Health Potion");
    inventory.add("Mana Potion");

    try {
        System.out.println(inventory.get(-1));
    }
    catch(IndexOutOfBoundsException e)
    {
        System.out.println("Invalid inventory selection " + e.getMessage());
    }
    System.out.println("Inventory access completed.");
}

int retrieveCharacterHealth(ArrayList<String> characterData, int index) {
    try {
       return Integer.parseInt(characterData.get(index));
    } catch (NumberFormatException e) {
        System.out.println("Not a number. " + e.getMessage());
        return -1;
    } catch (IndexOutOfBoundsException e) {
        System.out.println("Invalid string positioning. " + e.getMessage());
        return -1;
    } finally {
        System.out.println("Character processing completed");
    }
}