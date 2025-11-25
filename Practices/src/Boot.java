import java.util.Scanner;

public class Boot {

	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		String str=new String();
		
		String st="Hello",name,h;
		String s1="i'm trying to solve it";
		String s3="Thanks for Conversation";
		String s2="Nothing";
		System.out.println("hey wats your name : ");
		name=s.nextLine();
		
		System.out.println("Hello I am Ai boot : ");
		str=s.nextLine();
		
		if(str.equalsIgnoreCase(st))
		{
			System.out.println("Hello "+name);
			System.out.println("How Can I Help you");
			h=s.nextLine();
			
			if(h.equalsIgnoreCase(s2))
			{
				System.out.println(s3);
				System.out.println("Thank you 🙏");
			}
			
			
		}
		
		

	}
}
