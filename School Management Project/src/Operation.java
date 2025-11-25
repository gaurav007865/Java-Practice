import java.util.Scanner;
public class Operation 
{	String name,username,password;
	String L_username,L_password;
	Scanner s1 = new Scanner(System.in);
	
	void Registration()
	{
		System.out.println("Enter Details: ");
		System.out.println("Enter Name: ");
		name=s1.nextLine();
		System.out.println("Create Username: ");
		username=s1.nextLine();
		System.out.println("Enter Password: ");
		password=s1.nextLine();
		
		System.out.println("ACCOUNT CREATED SUCCESSFULLY!");
	}
	
	void show()
	{
		System.out.println("Name: "+name);
		System.out.println("username: "+username);
		System.out.println("pass: "+password);
	}

	public void setData() {
		
		name="admin1";
		username="a1";
		password="a1";
		
	}
	
}
