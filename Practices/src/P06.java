import java.util.Scanner;

class MyException extends Exception
{
	public MyException() {
		super();
	}
public MyException(String m) {
		super(m);
	}
	int a;
	Scanner s = new Scanner(System.in);
	void fun() throws MyException
	{
		System.out.println("Enter Your Age : ");
		a= Integer.parseInt(s.nextLine());
		if(a>=18)
		{
			System.out.println("Welcome User ");
		}
		else
		{
			throw new MyException("Error 202 User Is Under 18");
		}
	}
	
}
class P06
{
	public static void main(String args[]) throws MyException
	{
		MyException m = new MyException();
		m.fun();
		
	}
}