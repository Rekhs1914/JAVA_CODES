package basic;

public class Package {
String name2()
{
String fname ="rekha";
String lname= "sethuraman";
return fname+lname;
}
public static void main(String[] args) {
	Package j= new Package ();
	String f= j.name2();
	System.out.println("WITH RETURN TYPE NO PARAMETER");
	System.out.println(f);
	System.out.println(j.name2());
}
}
