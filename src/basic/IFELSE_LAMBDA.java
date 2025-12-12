package basic;
interface Condition{
	void ifelse (int a,int b);
	public static void add()
	{
		int a =10;
		int b=20;
		System.out.println("addition value is :"+(a+b));
	}

public static void sub1() {
	int a=10;
	int b=20;
	if (a>b) {
		System.out.println("A IS BIG");
	}
	else {
		System.out.println("B IS BIG");
	}
}
}
public class IFELSE_LAMBDA {

	public static void main(String[] args) {
		Condition cos =(a,b)->{
			if(a==b) {
				System.out.println("same number");
			}
			else {
				System.out.println("diff number");
			}
	};

cos.ifelse(10,10);
Condition.add();
Condition.sub1();
	}
}
