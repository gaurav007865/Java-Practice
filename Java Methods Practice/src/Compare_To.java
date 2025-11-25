
public class Compare_To {

	public static void main(String[] args) 
	{

		String s1=new String("Java");
		String s2=new String("java");
		if(s1.compareTo(s2)==0)
		{
			System.out.println("Both are equal");
		}
		else if(s1.compareTo(s2)>0)
		{
			System.out.println(s1+" Greater than "+s2);
		}
		else
		{
			System.out.println(s1+" Greater than "+s2);
		}
			
	}

}
