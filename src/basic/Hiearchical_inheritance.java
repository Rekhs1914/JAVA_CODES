package basic;
class Animal_1{
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog1 extends Animal_1{
	void bark() {
		System.out.println("dog is barking");
	}
}
class cat1 extends Animal_1{
		void meow() {
			System.out.println("cat is meowing...");
		}
}
public class Hiearchical_inheritance {

	public static void main(String[] args) {
		dog1 obj = new dog1();
		obj.eat();
		obj.bark();
	cat1 obj1=new cat1();
	obj1.eat();
	obj1.meow();
	}
	

	}


