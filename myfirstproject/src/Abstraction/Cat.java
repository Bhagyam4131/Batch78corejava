package Abstraction;

public class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("cat sound: meow meow");
		
	}

	@Override
	public void eat() {
		System.out.println("cat eat to rat");
		
	}

	@Override
	public void walk() {
		System.out.println("cat walk in cat-walk");
		
	}
	

}
