package basic;
class ANIMALS {
	void eat () {
		System.out.println("animal is eating");
	}
}
class Cow extends ANIMALS{
	void sound() {
		System.out.println("moooo");
	}
}
public class Single_inheritance {

	public static void main(String[] args) {
	 Cow obj = new Cow();
	 obj.eat();
	 obj.sound();
	 
	}

}
