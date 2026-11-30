package Abstraction;

public abstract class AnimalTest implements Animal {

	public static void main(String[] args) {
		Animal c=new Cat();
		c.sound();
		c.eat();
		c.walk();

	}
}

	