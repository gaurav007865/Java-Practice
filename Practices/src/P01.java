
public class P01
{

	public static void main(String[] args)
	{

		
		String s=new String("i am Gaurav");
		
		StringBuffer sb=new StringBuffer();
		
			for(int i=s.length()-1;i>=0;i--)
				{
					
					sb.append(s.charAt(i));
					
				}
			
			s = sb.toString();
			
			String s1[]= s.split(" ");
		
			
			for(int i=s1.length-1;i>=0;i--)
			{
				System.out.print(s1[i]+" ");
			}
				
	}

}
