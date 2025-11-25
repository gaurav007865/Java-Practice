import java.util.Scanner;

class NewException extends Exception
{
	public NewException(String m) {
		super(m);
	}
	
}
public class P09 {

	public static void main(String[] args) throws NewException
	{
		Scanner s = new Scanner(System.in);
		int a;

		System.out.println("Enter Age: ");
		a=Integer.parseInt(s.nextLine());
		if(a>=18)
		{
			System.out.println("Welcome User");
		}
		else
		{
			throw new NewException("User Under Age");
		}
		
		
	}

}
