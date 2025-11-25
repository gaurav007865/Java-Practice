import java.util.Scanner;

class Test01
{	double a,b;
	void setf(double a,double b)
	{
		this.a=a;
		this.b=b;
		
	}
	double getf()
	{
		return a*b;
	}
}



public class Practice_Multiplication_of_two_Numbers 
{

	public static void main(String[] args) 
	{
		double a,b;
		Scanner s = new Scanner(System.in);
		try
		{
			System.out.println("Enter Two Number For Multiplication : ");
			a=Double.parseDouble(s.nextLine());
			b=Double.parseDouble(s.nextLine());
			
			Test01 t = new Test01();
			t.setf(a,b);
			System.out.println("Multiplication is : "+t.getf());
		}
		catch( NumberFormatException n)
		{
			System.out.println("Enter Number Not Alphabet... "+n);
		}
		finally
		{
			String st[]=new String[2];
			main(st);
		}
		
		

	}

}
