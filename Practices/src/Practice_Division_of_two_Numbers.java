import java.util.Scanner;
class Test02
{	double a,b;
	void setf(double a,double b)
	{
		this.a=a;
		this.b=b;
	}
	double getf()
	{
		return a/b;
	}
}
public class Practice_Division_of_two_Numbers {

	public static void main(String[] args) 
	{
		double a,b;
		Scanner s = new Scanner(System.in);
		try
		{
			System.out.println("Enter Two Numbers For Division : ");
			a=Double.parseDouble(s.nextLine());
			b=Double.parseDouble(s.nextLine());
			Test02 t = new Test02();
			t.setf(a,b);
			System.out.println("Division is : "+t.getf());	
		}
		catch( NumberFormatException n)
		{
			System.out.println(n);
		}
		finally
		{
			String st[]=new String[2];
			main(st);
		}
	
	}

}