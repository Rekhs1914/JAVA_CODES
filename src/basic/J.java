package basic;
import java.util.Scanner;
public class J {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter your full name:");
	        String fullName = sc.nextLine();
	        System.out.println("name:"+fullName);
	        System.out.println("Enter your age:");
	     
	        int age = sc.nextInt();
	        System.out.println("AGE:"+age);
	        sc.nextLine(); // clear buffer

	        System.out.println("Enter your occupation:");
	        String occupation = sc.nextLine();
	        System.out.println("occupation:"+occupation);
}
}