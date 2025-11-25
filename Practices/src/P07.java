import java.util.Scanner;
class Ex extends Exception
{	
	Ex()
	{
		super();
	}
	Ex(String m)
	{
		super(m);
	}
	
	int n,n1,result;
	Scanner s = new Scanner(System.in);
	void fun() throws Ex
	{
		System.out.println("Enter Your Age : ");
		n=Integer.parseInt(s.nextLine());
		if(n>=18)
		{
			System.out.println("Welcome User");
		}
		else
		{
			throw new Ex("404 Error User is Under 18");
		}
	}
	
}

public class P07
{
	
	public static void main(String[] args) throws Ex
	{
		
			Ex x = new Ex();
			x.fun();
		
		
		
		
	}

}
