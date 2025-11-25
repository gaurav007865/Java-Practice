import java.util.Scanner;

public class Main16 {

	public static void main(String[] args) 
	{
		int x=0;
		Scanner s = new Scanner(System.in);
		int n=5;
		String[] s1={"gibblegabbler"};
		
		for(int i=0;i<s1.length;i++)
		{
			for(int j=0+1;j<s1.length;j++)
			{
				if(s1[i].equals(s1[j]))
				{
					System.out.println("Repeated: "+s1[i]);
					x++;
				}
			}
			if(x==1)
			{
				System.out.println(s1[i]);
			}
		}
		System.out.println("Hello");
		
	}

}
//The given string is: gibblegabbler
//The first non repeated character in String is: i