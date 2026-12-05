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
