import java.util.Scanner;

public class Operation
{
	int roll;
	double phy;
	double che;
	double math;
	double sum,average;
	Scanner s = new Scanner(System.in);
	void setf()
	{

		System.out.println("Enter Roll: ");
		roll=Integer.parseInt(s.nextLine());
		
		System.out.println("Enter Paper 1 marks: ");
		phy=Double.parseDouble(s.nextLine());
		
		System.out.println("Enter Paper 2 marks: ");
		che=Double.parseDouble(s.nextLine());

		System.out.println("Enter Paper 3 marks: ");
		math=Double.parseDouble(s.nextLine());
		
		sum=phy+che+math;
		average=(sum/300)*100;
		
	}
	void getf()
	{
		System.out.println("Roll: "+roll);
		System.out.println("Paper 1: "+phy);
		System.out.println("Paper 2: "+che);
		System.out.println("Paper 3: "+math);
		System.out.println("Average: "+average);
		
	}
}
