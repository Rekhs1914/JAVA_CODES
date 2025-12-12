package basic;
class Animal_a{
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog_a extends Animal_a{
	void bark() {
		System.out.println("dog is barking");
	}
}
class puppy_a extends dog_a{
	void weep() {
		System.out.println("puppy is weeping");
	}
}
public class Multi_inheritance {
	public static void main (String[]args) {
		puppy_a obj=new puppy_a();
		obj.eat();
		obj.bark();
		obj.weep();
	}

}
