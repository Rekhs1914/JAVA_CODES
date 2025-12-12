package basic;
interface Greeting{
	void sayhello();
	default void dislay() {
		System.out.println("hello");
	}
}

public class LAMBDA {
	public static void main(String[] args) {
		Greeting greet = ()->
				{
			System.out.println("hello this id lambda");
				};
				greet.sayhello();
				greet.sayhello();
				greet.sayhello();
			
	}
	
}

