package basic;
class poly {
	void display() {
		System.out.println("simple function");
		
	}
void display(int a) {
	System.out.println(a);
	
}
void display (int a ,int b) {
	if (a<b) {
		System.out.println(a);
		
	}
	else {
		System.out.println(b);
		
	}
}
}

public class POLYMORPHISM {

	public static void main(String[] args) {
		System.out.println("METHOD OVERLOAD");
		poly obj=new poly ();
		obj.display();
		obj.display(5);
		obj.display(22,8);
		
	}

	}


