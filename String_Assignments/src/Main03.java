import java.util.Scanner;
public class Main03 
{

	public static void main(String[] args)
	{
		
		Scanner s = new Scanner(System.in);
		String s1=new String("This is exercise 1");
		String s2=new String("This is Exercise 1");
//		System.out.println("Enter String 1: ");
//		s1=s.nextLine();
//		
//		System.out.println("Enter String 2: ");
//		s2=s.nextLine();
		if(s1.compareTo(s2)==0)
		{
			System.out.println("Both Strings are equal");
		}
		else if(s1.compareTo(s2)>0)
		{
			System.out.println(s1+" Is Greater than "+s2);
		}
		else
		{
			System.out.println(s2+" Is Greater");
		}
	}

}
