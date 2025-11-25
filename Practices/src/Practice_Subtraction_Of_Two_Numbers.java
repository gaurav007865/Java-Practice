import java.util.Scanner;

public class Practice_Subtraction_Of_Two_Numbers {

	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		double a;
		double b;
		try
		{
			System.out.println("Enter Two Numbers For Subtraction : ");
			a=Double.parseDouble(s.nextLine());
			b=Double.parseDouble(s.nextLine());
			System.out.println("Subtraction is : "+(a-b));
		}
		catch(NumberFormatException n)
		{
			System.out.println(n+"\nEnter Numbers..."+"\n"+"You Entered Alphabets..!");
		}
		finally
		{
			String st[]=new String[2];
			main(st);
		}
		


	}

}
