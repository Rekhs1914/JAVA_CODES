package basic;
interface A1 {
	void showA();
	
}
interface B1{
	void showB();
	
}
class C1 implements A1,B1{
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
class D extends C1{
	void showD() {
		System.out.println("this is from D");
	}
}
public class HYBRID{

	public static void main(String[] args) {
		D obj=new D();
	    obj.showA();
	    obj.showB();
	    obj.showC();
	    obj.showD();
	}
	

	}



