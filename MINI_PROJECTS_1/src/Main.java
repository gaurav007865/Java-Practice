import java.util.Scanner;

class Student
{
	String name;
	String Salary;
	int date;
	
	void setf()
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Name: ");
		name=s.nextLine();
		System.out.println("Enter Salary: ");
		Salary=s.nextLine();
		System.out.println("Enter Date of joining: ");
		date=Integer.parseInt(s.nextLine());
		
	}
	
	void getf()
	{
		System.out.println("  "+name+"\t\t"+Salary+"\t\t"+date);
		

	}
}
public class Main {

	public static void main(String[] args) 
	{
		Student St[]=new Student[3];
		for(int i=0;i<St.length;i++)
		{
			St[i]=new Student();
			St[i].setf();
			
		}
		System.out.println();
		System.out.println("|  Name   | Salary  | Date of joining |");
		for(int j=0;j<St.length;j++)
		{
			St[j].getf();
		}
		
		
	}

}
/*
Write a program to print the name,
 salary and date of joining of 10 employees in a company.
Use array of objects.
*/