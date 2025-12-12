package basic;
class mammal{
	String name="Animal";
	public void sound() {
		System.out.println("ANIMAL MAKES SOUND");
	}
}
class cat5 extends mammal{
	String name="dog";	
	public void sound() {
		super.sound();
		System.out.println("dog barks");
	}
void printInfo() {
	System.out.println("parent name:"+ super. name);
	super.sound();
	System.out.println("child name:"+name);
	sound();
}
}
public class Override {

	public static void main(String[] args) {
		mammal obj3 = new mammal();
		obj3.sound();
		cat5 obj4= new cat5 ();
		obj4.sound();
		obj4.printInfo();
		
		
		

	}

}
