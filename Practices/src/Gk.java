import java.util.Scanner;

public class Gk {

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		int n;
		System.out.println("Enter Starting Range : ");
		
		n=Integer.parseInt(sc.nextLine());
		String s1[]=new String[20];
		String s2="BA1000";
		String s="BA";
		for(int i=0;i<=10;i++)
		{
			s1[i]=s+n;
			System.out.println(s1[i]);
			n++;
			
		}
		for(int j=0;j<=10;j++)
		{
			System.out.println(s1[j]);
			
		}
		
		
		
	}

}
