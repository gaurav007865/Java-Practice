import java.util.Scanner;

public class Main1 {

	static
	{
		System.out.println("WELCOME TO BANK ACCOUNT SYSTEM");
	}
	
	public static void main(String[] args) 
	{	
		Scanner sc = new Scanner(System.in);
		int choice=1;
		int choice1=1;
		int n=1,x=0;
		boolean bo=false;
		String username,password;
		
		Operations op[]=new Operations[50];
		while(choice!=0)
		{
		Operations.loginpage();
		choice=Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		case 1: 
			System.out.println("||---Create Account---||");
			for(int i=x;i<x+n;i++)
			{
				op[i]=new Operations();
				op[i].createaccount();
			}
			x=x+n;
			

			break;
		case 2:
			System.out.println("||---Login---||");
			System.out.println("Enter Username : ");
			username=sc.nextLine();
			System.out.println("Enter Password : ");
			password=sc.nextLine();
			for(int k=0;k<x;k++)
			{	
				if(username.equals(op[k].Create_Username) && password.equals(op[k].Create_Password))
				{	bo=true;
					System.out.println("Login Successful");
					System.out.println("---------------------------------");
					System.out.println("| Welcome --> "+op[k].Create_Name+"\t\t\t|");
					System.out.println("---------------------------------");
					System.out.println("Your Details : ");
					op[k].show();
					
					System.out.println("If you want to change Your\n1]Name \n2]Last-Name \n3]Mother-Name \n3]Address \n4]Account Type \n0]Logout");
					while(choice1!=0)
					{
					
					System.out.println("Enter choice if you want to Change : ");
					choice1=Integer.parseInt(sc.nextLine());
					switch(choice1)
					{
					case 1:
						System.out.println("Change Name");
						
						break;
					case 2:
						System.out.println("Change Last Name");
						
						break;
					case 3:
						System.out.println("Change Mother Name");
						
						break;
					case 4:
						System.out.println("Change Address");
						address=sc.nextLine();
						address=op[k].Create_Address;
						System.out.println("Address Change Successfully..!");
						break;
					case 5:
						System.out.println("Change Account-type");
						
						break;
					case 0:
						System.out.println("Logged-out");
						break;
						default:
							System.out.println("Invalid Choice..!");
							break;
					}
				}
					
					
				}
				else
				{ bo=false;
					System.out.println("Invalid  Creditals");
				}
			}
			
			
			
			
			
			
			
			break;
		case 0:
			System.out.println("Exit");
			for(int j=0;j<x;j++)
			{
				op[j].show();
			}
			break;
			default:
				System.out.println("Invalid choice");
				break;
		}
		}
		
	}
}
/*
int choice1=1;//For Enter
		int X=0,N=1;//For Data Store
		Operations op[]=new Operations[50];
		
		
		while(choice1!=0)
		{
			Operations.loginpage();
			choice1=Integer.parseInt(sc.nextLine());

		
		switch(choice1)
		{
		case 1:
			System.out.println("|| Create Your New Account ||");
			
			for(int i=X;i<N;i++)
			{
				op[i]=new Operations();
				op[i].createaccount();
			}
			X=X+N;
			break;
		case 2:
			System.out.println("|| Login ||");
			break;
		case 0:
			System.out.println("Exit");
			break;
			default:
				System.out.println("Invalid Choice");
				break;
		}
	}
	


*/