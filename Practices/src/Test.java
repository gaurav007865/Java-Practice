import java.util.LinkedList;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);	
	LinkedList<String> l = new LinkedList<String>();
	String s;
	int k=1000;
	for(int i=1;i<=5;i++)
	{
	 l.add("CL"+k+"AST");
	 k++;
	}
	System.out.println(l);
	System.out.println("Enter Target : ");
	s=sc.nextLine();
	for(int p=1;p<=5;p++)
	{
	if(l.contains(s))
	{
		System.out.println("Target Fixed...!");
		break;
	}
	else
	{
		System.out.println("Delayed...");
	}
	}
	
	
	}

}
