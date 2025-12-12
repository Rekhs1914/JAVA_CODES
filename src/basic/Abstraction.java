package basic;
abstract class Animal {
	abstract void sound();
void eat () {
	System.out.println("THIS ANIMAL EATS FOOD");
}
}
class Dog extends Animal {
	void sound () {
		System.out.println("dog barks");
	}
}
public class Abstraction {
	public static void main (String[]args) {
		Animal a= new Dog ();
		a.sound();
		a.eat();
	}

}
