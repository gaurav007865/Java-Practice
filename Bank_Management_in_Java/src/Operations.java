import java.util.Scanner;

public class Operations
{	String Create_Name,Create_Last_Name,Create_Mother_Name,Create_Address,Create_Accounttype,Create_Username,Create_Password;
	int choice1;
	public Operations() {

	 Create_Name=Create_Last_Name=Create_Mother_Name=Create_Address=Create_Accounttype="Not Set Yet";

	}
	Scanner sc = new Scanner(System.in);
	static void loginpage()
	{
		System.out.println("1. CREATE NEW ACCOUNT");
		System.out.println("2. LOGIN");
		System.out.println("0. EXIT");
		System.out.println("Enter Your Choice : ");
	}
	
	void createaccount()
	{
		System.out.println("First Name : ");
		Create_Name=sc.nextLine();
		System.out.println("ok...");
		
		System.out.println("Last Name : ");
		Create_Last_Name=sc.nextLine();
		System.out.println("ok...");
		
		System.out.println("Mother Name : ");
		Create_Mother_Name=sc.nextLine();
		System.out.println("ok...");
		
		System.out.println("Enter Address : ");
		Create_Address=sc.nextLine();
		System.out.println("ok...");
		
		System.out.println("Select Account Type :");
		System.out.println("1. Saving Account");
		System.out.println("2. Current Account");
		System.out.println("0. Back to Main Menu");
		choice1=Integer.parseInt(sc.nextLine());
		switch(choice1)
		{
		case 1:
			System.out.println("-- Saving Account --");
			Create_Accounttype="Saving";
			break;
		case 2:
			System.out.println("-- Current Account --");
			Create_Accounttype="Current";
			break;
		case 0:
			System.out.println("Backed To Main Menu");
			break;
			default:
				System.out.println("Invalid Choice");
				break;
				
		}
		System.out.println("Create Username : ");
		Create_Username=sc.nextLine();
		System.out.println("Create Password : ");
		Create_Password=sc.nextLine();
		System.out.println("Account Creation Successfull..!");
		
		
	}
	
	void show()
	{
		System.out.println("---------------------------------");
		System.out.println("|\tName : "+Create_Name+"\t\t|");
		System.out.println("|\tLast Name : "+Create_Last_Name+"\t\t|");
		System.out.println("|\tMother Name : "+Create_Mother_Name+"\t\t|");
		System.out.println("|\tAddress : "+Create_Address+"\t\t|");
		System.out.println("|\tAccount type : "+Create_Accounttype+"\t|");
		//System.out.println("__________________________________");
		System.out.println("---------------------------------");
		
		
	}
}
/*
----CREATE ACCOUNT----

First Name : Chandrakant
ok..

Last Name : Bobade
ok..

Mother Name : Prabhawati
ok..

Address : Nagpur
ok..

Select Account Type :
1. Saving Account
2. Current Account
0. Back to Main Menu

Choice : 1

Saving Account ok..

Create UserName: hero
Create Password: 123

ACCOUNT CREATED SUCCESSFULLY....!

*/