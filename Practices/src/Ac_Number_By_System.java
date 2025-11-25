import java.util.Scanner;

public class Ac_Number_By_System {

	public static void main(String[] args) 
	{
		Scanner s= new Scanner(System.in);
		String st="BA";
		int x=0,n;
		int i=1000,Limit=100;
		String stt[]=new String[Limit];
		String sttt;
		boolean bl=false;
		//int f=0;
		System.out.println("Enter Number of ID to be Generate : ");
		n=Integer.parseInt(s.nextLine());
		for(int j=x;j<x+n;j++)
		{
			stt[j]=st+i;			
			i++;
		}
		x=x+n;
		for(int k=0;k<x;k++)
		{
			System.out.println(""+(k+1)+ " Generated ID Is : "+stt[k]);
		}
		System.out.println("Enter Number: ");
		sttt=s.nextLine();
		for(int j=0;j<x;j++)
		{
			if(sttt.equals(stt[j]))
			{
				System.out.println("Welcome User..");
				bl=true;
			}
			
		}
		if(bl==false)
		{
			System.out.println("Not match");
		}
		
	}

}
