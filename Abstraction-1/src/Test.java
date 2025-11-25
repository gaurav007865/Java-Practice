import java.util.Scanner;
class A
{
	void m(int x,int y)
	{
		x+=y;
		System.out.println("Addition is : "+x);
	}
}
public class Test  {

	public static void main(String[] args)  {
		Scanner sc = new Scanner(System.in);
		int a,b;
		try
		{
			System.out.println("Enter Number : ");
			a=Integer.parseInt(sc.nextLine());
			b=Integer.parseInt(sc.nextLine());
			A a2 = new A();
			a2.m(a, b);
		}
		catch(NumberFormatException n)
		{
			System.out.println(n);
		}
		finally
		{
			String st[]= new String[2];
			main(st);
		}
		
		
		
	}
	
}
