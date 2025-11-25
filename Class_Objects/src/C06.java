import java.util.Scanner;

class Average
{
	double a,b,c;
	double average,sum=0;
	void calculate()
	{
		Scanner s= new Scanner(System.in);
		System.out.println("Enter Marks of 3 subjects: ");
		a=Double.parseDouble(s.nextLine());
		b=Double.parseDouble(s.nextLine());
		c=Double.parseDouble(s.nextLine());		
	}
	void average()
	{
		sum=a+b+c;
		average=(sum/300)*100;
		System.out.println(average);
	}
	
}
public class C06 {

	public static void main(String[] args)
	{

		Average a = new Average();
		a.calculate();
		a.average();
		
	}

}
/*
Print the average of three numbers entered by user by creating a class named
 'Average' having a method to calculate and print the average.
*/