# JavaGPT
Java through ChatGPT, taking my own notes and solving problems, not asking for solutions

# Day 17
Translated everything in C++ to Java. Just basic concepts from variables, basic data structure (ArrayList instead of vector), functions, classes, conditionals and loops.

# Day 18
(.1) Inheritance - Imagine we want three character types: Warrior, Mage, and Rogue. The IS-A relationship. Use 'extends'. 

(.2) Constructors - Not inherited. Use 'super'.

(.3) Overriding - We want the armor of the Warrior class to be calculated when doing takeDamage. Use '@Overide'. And you can also use super.method() to use the parent class method with the @Overide. 

(.4) Runtime Polymorphism - upcasting is when you do Character losse = new Warrior("Losse", 150, 30, 10); The reference object type is Character and the actual object type is Warrior. The reference determines which methods to call at compile and the actual determines which to call at runtime.

(.5) Abstract Classes - Use public abstract class Character { } when you want every Character to be a type of Character, like Warrior, Mage, Rogue, or Monster. You can then use abstract methods to allow the different Characters to implement their own logic. Abstract Methods and classes force errors in the editor unless you do them correctly. This causes you to make the proper logic for classes and characters, especially weeks from now. Where Polymorphism will result in default logic, Abstraction forces you to make the logic per character. 

(.6) Independent Assessment - What a coincidence. I wanted to make Losse a Rogue. ChatGPT just suggested I make a Rogue on my own. I'll rename the losse character to rubbe and make losse a Rogue. This part is all on my own (unless I get stuck).

# Day 19
(.1) Introduction to Interfaces - What if we want objects that can receive damage but are not characters, like WoodenCrate and CastleWall? An interface defines a contract that implementing classes agree to satisfy. 

public interface Damagable {
	void takeDamage(int damage);
}

public class WoodenCrate implements Damagable {
	privatee int durability = 50;
	
	Overide
	public void takeDamage(int damage) {
		durability = Math.max(0, durability - damage);
}
}

Interfaces are widely used to allow different services, repositories, and other software components to work interchangeably. 

12042026 -> First off, I changed what I am asking from ChatGPT. I am now having it gradually give me the ability to do the software design and requirements analysis. I noticed I'm good at coding, but only with clear instructions. I want to give myself those instructions by developing my weakest skill, software design.

(.2) Multiple Interfaces - This actually feels like software engineering now! It was too easy just answering the designs ChatGPT was giving me. Now I gotta build from the ground up myself. This will be much more effective, and difficult. I learned about interface segregation principle (making a new interface that effects some but not all classes) and single source of truth (don't introduce a feature that operates exactly like another feature) and regression testing (verify that introducing a new feature hasn't broken previously working functionality). 

I made a new interface called Repairable that can be added to classes that can restore durability. It isn't added to the WoodenCrate but it is added to the CastleWall and future classes that may need it. It has a simple int function of applyRepair that adds the amount given to the durability. A CastleWall has a maximum that it will then Override the function with then it returns the durability minus the initial durability. Destroyed objects cannot be repaired, and 0 and negative repair amounts result in nothing...

(.3) This section was a review of Concrete vs Abstract Classes. Concrete Classes can be overriden, and they have a presence in the code. You can create them. Abstract Classes must be overriden and you cannot create them. Instead you must extend from them to make a class that is related. For instance, you can't have a Weapon Object, but you can extend a Dagger class/object from Weapon. 

(.4) Composition. This is a HAS-A relationship. Remember, Inheritance is a IS-A relationship. A Rogue IS-A Character who HAS-A Dagger which IS-A Weapon. Think of it like it sounds: Composition is adding to something. So you add components to a Character to build something unique. 

In Java, you model this relationship by storing a reference to an object as an instance field. 

public class Engine {
    public void start() {
        System.out.println("Engine started!");
    }

    public void stop() {
        System.out.println("Engine stopped!");
    }
}

public class Car {
    private Engine engine;

    public Car() {
        this.engine = new Engine();
    }

    public void startCar() {
        engine.start();
    }

    public void stopCar() {
        engine.stop();
    }
}

The car is using delegation to have the engine instance perform its functionality.

# December 16, 2026

I decided knowing all the requirements and design are not necessary at this stage. I am not even a junior programmer but I'm doing senior level work. We'll go back to the coding and less design. 

(.5) Going back to the CharacterManagementSystemJava project. 

I implemented the Weapon class into my main system and now the characters can equip weapons freely. I tested with ChatGPT to determine attack power from being equipped and using special attacks like for the Mage and Rogue. 

(.6) More items, introducing an inventory and consumables. 

I got a little stuck trying to figure out how to do this as this is Independent and I'm still taking baby steps: 

ChatGPT: 
Whenever you're confused about where to put code, ask yourself three questions:
- Ownership: Which object owns this data?
- Responsibility: Which object should perform this action?
- Reusability: Will multiple classes need this functionality?

Starting once again after a break, a short stream of Fortnite, a couple of beef jerkys and a 5 hour energy shot. 

ChatGPT suggested that I break the problem down, which I should have thought of before.

Open/Closed Principle: Software should be open for extention but closed for modification. 

# Lesson 20 

From now on, we are calling these lessons instead of days. It started taking longer than one day to finish one...

This Lesson is about exception handling. 

(.1) There are compliation errors, runtime exceptions and logic errors. 
compliation errors are when you miss something like a semicolon
runtime exceptions are something like integer divison by 0 
logic error is maybe subtracting damage = 150 from health = 100 and getting a negative number. 

(.2) try and catch blocks to handle exceptions.

try is used to try some code that might have an exception and catch is used to display what went wrong. The code continues from there. 
Some exceptions include ArithmeticException and IndexOutOfBoundsException. You can combine your own message with an e.getMessage(). These use Inheritance and are subclasses of the RuntimeException class, which is a subclass of the Exception class. 

(.2B) multiple catch blocks

You can put multiple catch blocks in a single try, but the order of operations matter. The child exceptions must come before their parent types. 

(.2C) finally 

Execute cleanup and other operations regardless of whether an exception occurs, under normal JVM execution. 

a finally block can execute even if try and catch have return statements. it executes before those returns happen. 

(.3) Throwing Exceptions 

Deliberately handle exceptions instead of doing it automatically through Java. 

public Character(String name, int health) {
    if (health <= 0) {
        throw new IllegalArgumentException(
                "Starting health must be positive.");
    }

    this.name = name;
    this.health = health;
}

(.4) New Direction

I wanted ChatGPT to move me in the direction of backend and enterprise development, so we are adjusting. 80% backend/enterprise and 20% game development for possible more stable career work since it is pretty hard getting into the game industry. 

Making a new BankingManagementSystem project. 

Unchecked vs checked exception, throw vs throws.

(.5) Creating custom exception classes

