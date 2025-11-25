
public class equalsignorecase {

	public static void main(String[] args)
	{

		String s1=new String("Example.com");
		String s2=new String("example.com");
		if(s1.equalsIgnoreCase(s2))
		{
			System.out.println("True");
		}
		else
		{
			System.out.println("False");
		}
		
		
	}

}
//Comparing example.com and example.com: true
//Comparing Example.com and example.com: false