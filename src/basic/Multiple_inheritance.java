package basic;
interface A {
	void showA();
	
}
interface B{
	void showB();
	
}
class C implements A,B{
	public void showA() {
		System.out.println("this is from a");
		
	}

public void showB() {
	System.out.println("this is from b");

}
void showC() {
	System.out.println("this is from c");
}
}

public class Multiple_inheritance {

	public static void main(String[] args) {
		C obj=new C();
	    obj.showA();
	    obj.showB();
	    obj.showC();
	}
	

	}


