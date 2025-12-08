package basic;
import java.util.Scanner;

public class Conditional {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	 System.out.println("Enter your surname:");
	 char surname = sc.next().charAt(0);
	 sc.nextLine();
	 System.out.println("Enter your name:");
	 String name = sc.nextLine();
	 System.out.println("Enter your age:");
	 int age= sc.nextInt();
	 System.out.println("Enter a float value:");
	 float f = sc.nextFloat();
	 System.out.println("Enter a double value:"); 
	 double d1=sc.nextDouble();
	 System.out.println("Enter a short value:");
	 short s1=sc.nextShort();
	 System.out.println("Enter a byte value:");
	 byte b= sc.nextByte();
	 System.out.println("\n your surname is:"+ surname);
	 System.out.println("\n your name is:"+ name);
	 System.out.println("\n your age is:"+ age);
	 System.out.println("\n entered float is:"+ f);
	 System.out.println("\n entered double is:"+ d1); 
	 System.out.println("\n entered short is:"+ s1);
	 System.out.println("\n entered byte is:"+ b);
	 sc.close();


	}

}
