public class Main16 {

	public static void main(String[] args) 
	{
		int x=0;
		String s1="gibblegabbler";
		for(int i=0;i<s1.length();i++)
		{
			for(int j=0;j<s1.length();j++)
			{
				if(s1.charAt(i)==s1.charAt(j))
				{
					//System.out.println("Repeated: "+s1[i]);
					x++;
				}
			}
			if(x==1)
			{
				System.out.println(s1.charAt(i));
				break;
			}
			x=0;
		}
		
	}

}
//The given string is: gibblegabbler
//The first non repeated character in String is: i