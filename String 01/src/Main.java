import java.util.Scanner;
public class Main 
{

	public static void main(String[] args) 
	{
		int x;
		
		Scanner s1 = new Scanner(System.in);
		
		String s=new String("Asterisc Computer Institute");
		
		for(int i=0;i<s.length();i++)
		{
			System.out.println("Enter Position: ");
			x=Integer.parseInt(s1.nextLine());
			
			System.out.println("The Character at Position "+x+" is:"+s.charAt(x));
		}
		
		
	}

}
