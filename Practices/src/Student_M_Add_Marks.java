import java.util.Scanner;

public class Student_M_Add_Marks {

	public static void main(String[] args) 
	{	double m[]=new double[5];
		double e[]=new double[5];
		double mk,mch,nm;
	boolean b=true;
	int x=0,n=3,ch=0;
	Scanner s = new Scanner(System.in);
		for(int i=x;i<x+n;i++)
		{
			System.out.println("Student "+(i+1));
			System.out.println("Enter Internal Marks : ");
			m[i]=Double.parseDouble(s.nextLine());
			System.out.println("Enter Externam Marks : ");
			e[i]=Double.parseDouble(s.nextLine());
		}
		x=x+n;
		do
		{
		System.out.println("1. Search");
		System.out.println("2. Update");
		System.out.println("3. Show");
		System.out.println("0. Exit");
		System.out.println("Enter Your Choice : ");
		ch=Integer.parseInt(s.nextLine());
		switch(ch)
		{
		case 1:
			System.out.println("Enter Marks for Search : ");
			mk=Double.parseDouble(s.nextLine());
			for(int k=0;k<x;k++)
			{
				if(mk==m[k]||mk==e[k])
				{
					System.out.println("Found..!");
					b=false;
				}

			}
			if(b)
			{
				System.out.println("Invalid");
			}
			break;
		case 2:
			System.out.println("Enter Marks to be change : ");
			mch=Double.parseDouble(s.nextLine());
			for(int l=0;l<x;l++)
			{
				if(mch==m[l])
				{
					System.out.println("Enter New Marks : ");
					nm=Double.parseDouble(s.nextLine());
					m[l]=nm;
				}
			}
			break;
		case 3:
			for(int j=0;j<x;j++)
			{
				System.out.println("Internal : "+m[j]+" External : "+e[j]);
			}
			break;
		case 0:
			System.out.println("Exit");
			break;
			default:
				System.out.println("Innvalid Choice");
				break;
		}
	}while(ch!=0);
		

	}

}
