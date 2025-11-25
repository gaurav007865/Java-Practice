import java.util.Scanner;
public class Practice_Addition_Of_Two_Numbers {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		double a;
		double b;
		try
		{
		System.out.println("Enter 2 Numbers For Addition : ");
		a=Double.parseDouble(s.nextLine());
		b=Double.parseDouble(s.nextLine());
		System.out.println("Addition Is : "+(a+b));	
		}
		catch( NumberFormatException e)
		{
			System.out.println(e+"Enter Numbers Not Alphabets...!");
		}
		finally
		{
			String st[]=new String[2];
			main(st);
		}
		
	}

}
