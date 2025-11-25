import java.util.Scanner;

class Area
{
	int area,length,breadth;
	void setDim(int length,int breadth)
	{
		this.length=length;
		this.breadth=breadth;
	}
	int getArea()
	{
		
		return length*breadth;
	
	}
}
public class C01 {

	public static void main(String[] args)
	{
		int length,breadth;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Length: ");
		length=Integer.parseInt(s.nextLine());
		
		System.out.println("Enter Breadth: ");
		breadth=Integer.parseInt(s.nextLine());
		
		Area a1=new Area();
		a1.setDim(length,breadth);
		System.out.println("Area: "+a1.getArea());
		
	}

}
/*
Write a program to print the area of a rectangle by creating a class named 'Area' having two methods.
 First method named as 'setDim' takes 
 length and breadth of rectangle as parameters and the second method named as 'getArea' 
 returns the area of the rectangle.
 Length and breadth of rectangle are entered through keyboard.
*/