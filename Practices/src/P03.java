import java.util.Scanner;

class R
{
	R(int i)
	{
		
	}
	R()
	{	this(1);
		System.out.println("Hello");
		
		
	}
	double a;
	double b;
	void sum(double a,double b)
	{
		this.a=a;
		this.b=b;
	}
	double show()
	{
		return a+b;
	}
	//a=this;
	
}
public class P03 {

	public static void main(String[] args)
	{
		double a;
		double b;
		R r = new R();
		Scanner s = new Scanner(System.in);
		try
		{
			System.out.println("Enter Two Numbers For Addition : ");
			a=Double.parseDouble(s.nextLine());
			b=Double.parseDouble(s.nextLine());
			r.sum(a,b);
			System.out.println("Addition Is : "+r.show());
			
		}
		catch( NumberFormatException n)
		{
			System.out.println(n+" Enter Numbers ex.1,2...");
		}
		finally
		{
			String st[]=new String[2];
			main(st);
		}
		
	}

}
