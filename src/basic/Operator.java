package basic;

public class Operator {

	public static void main(String[] args) {
		int a=5,b = 10;
		System.out.println("arithmetric operators");
		System.out.println("a+b:"+(a+b)); 
		System.out.println("a-b:"+(a-b)); 
		System.out.println("a*b:"+(a*b)); 
		System.out.println("a/b:"+(a/b)); 
		
		System.out.println("relational operators");
		System.out.println("a==b:"+(a==b)); 
		System.out.println("a!=b:"+(a!=b)); 
		System.out.println("a>b:"+(a>b)); 
		System.out.println("a<b:"+(a<b)); 
		System.out.println("a>=b:"+(a>=b)); 
		System.out.println("a<=b:"+(a<=b)); 
		
		boolean x=true  ,y=false;
		System.out.println("logical operators");
		System.out.println("x&&y:"+ (x&&y));
		System.out.println("x||y:"+ (x||y));
		System.out.println("!x:"+ (!x));
		
		System.out.println("bitwise operators");
		System.out.println("a&b:"+(a&b)); 
		System.out.println("a|b:"+(a|b)); 
		System.out.println("a^b:"+(a^b)); 
		System.out.println("~a:"+(~a)); 
		System.out.println("a<<2:"+(a<<2)); 
		System.out.println("a>>2:"+(a>>2)); 
		
		int c=10;
		System.out.println("assignment operators");
		c+=5; System.out.println("c+=5:"+c); 
		c-=3; System.out.println("c-=3:"+c); 
		c*=2; System.out.println("c*=2:"+c); 
		c/=5; System.out.println("c/=5:"+c); 
		
		System.out.println("unary operators");
		int d=10;
		int e=5;
		System.out.println("+a:"+d); 
		System.out.println("-b:"+e);
		System.out.println("++a:"+(++d));
		System.out.println("--b:"+(--e));
		System.out.println("b--:"+(e--));
		
		System.out.println("ternary operators");
		String result=(a>b)?"a is greater": "b is greater ";
		System.out.println("result:"+ result);
		
		
	}
	
	

}
