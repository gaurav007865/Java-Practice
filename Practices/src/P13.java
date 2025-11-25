import java.util.Scanner;

class Danger extends Exception
{
	public Danger() {
		
	}
	public Danger(String m) {
		super(m);
	}
	void  fun() throws NumberFormatException
	{	
		Scanner s = new Scanner(System.in);
		int n;
		System.out.println("Enter Number : ");
		n=Integer.parseInt(s.nextLine());
		
	}
}
public class P13 {

	public static void main(String[] args) throws Danger
	{

		
		Scanner sc = new Scanner(System.in);
		int age;
		Danger d =new Danger();
		System.out.println("Enter Your Age : ");
		age=Integer.parseInt(sc.nextLine());
		if(age>=18)
		{
			System.out.println("Valid For Voting");
			try
			{
				d.fun();	
			}
			catch(NumberFormatException n)
			{
				System.out.println("Error alla");
			}
			System.out.println("Hello Student");
			
			
		}
		else
		{
			throw new Danger("User Under 18");
		}
		
	}

}





