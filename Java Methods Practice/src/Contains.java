import java.util.Scanner;

public class Contains {

	public static void main(String[] args)
	{
		
		Scanner s= new Scanner(System.in);
		String s1=new String("PHP Exercises and Python Exercises");
		String s2;
		
		
		System.out.println("Enter Data: ");
		s2=s.nextLine();

		if(s1.contains(s2))
		{
			System.out.println("True");
		}
		else
		{
			System.out.println("False");
		}
	}

}
//Original String: PHP Exercises and Python Exercises
//Specified sequence of char values: and
//true