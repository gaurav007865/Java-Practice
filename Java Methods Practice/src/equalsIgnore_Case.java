
public class equalsIgnore_Case {

	public static void main(String[] args) 
	{
		String s1=new String("Stephen Edwin King");
		String s2=new String("stephen edwin king");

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
