import java.util.Scanner;

class Area001
{
	int length,breadth;
	Area001(int length,int breadth)
	{
		this.length=length;
		this.breadth=breadth;
	}
	int returnArea()
	{
		return length*breadth;
	}
	
}
public class C05 {

	public static void main(String[] args)
	{

		Scanner s = new Scanner(System.in);
		int length,breadth;
		System.out.println("Enter Length: ");
		length=Integer.parseInt(s.nextLine());
		
		System.out.println("Enter Breadth: ");
		breadth=Integer.parseInt(s.nextLine());
		
		Area001 a = new Area001(length,breadth);
		System.out.println("Area : "+a.returnArea());
		
	}

}
/*
Write a program to print the area of a rectangle by 
creating a class named 'Area' taking the values of its length and breadth as parameters
 of its constructor and having a method named 'returnArea' which returns the area of the rectangle.
 Length and breadth of rectangle are entered through keyboard.   
*/