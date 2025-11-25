
public class endsWith {

	public static void main(String[] args) 
	{

		String s1=new String("Python Exercises");
		String s2=new String("Python Exercise");
		String s3=new String("se");
		
		if(s1.endsWith(s3))
		{
			System.out.println("True");
		}
		else
		{
			System.out.println("False");
		}
		
	}

}
//"Python Exercises" ends with "se"? false
//"Python Exercise" ends with "se"? true
