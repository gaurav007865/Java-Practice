import java.util.Scanner;
class MException extends Exception 
{
	public MException() {
		super();
	}
	public MException(String msg) {
		super(msg);
	}
	void m() throws NumberFormatException,ArrayIndexOutOfBoundsException,MException
	{
		System.out.println("Hii");
	}
	
}


public class P08  {

	public static void main(String[] args) throws MException
	{
		Scanner s = new Scanner(System.in);
		int a;
		//MException m = new MException();
		//m.m();
		System.out.println("Enter Age : ");
		a=Integer.parseInt(s.nextLine());
		if(a>=18&&a<=100)
		{
			System.out.println("Welcome Gaurav ");
		}
		else if(a>=100)
		{
			throw new MException("User Out of Age Error 404");
		}
		else
		{
			throw new MException("User Is Under 18 Error 202");
		}

	}
}

