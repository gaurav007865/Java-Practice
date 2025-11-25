
class Rectangle
{
	int length;
	int breadth;
	Rectangle(int length,int breadth)
	{
		this.length=length;
		this.breadth=breadth;
	}
	
	int ret()
	{
		return length*breadth;
	}
	
}
public class C04 {

	public static void main(String[] args)
	{

		Rectangle r = new Rectangle(4,5);
		System.out.println("Area :"+r.ret());
		
		Rectangle r1 = new Rectangle(5,8);
		System.out.println("Area: "+r1.ret());
		
		
		
	}

}
/*
Write a program to print the area of two rectangles having 
sides (4,5) and (5,8) respectively by creating a class named 'Rectangle' with a method named 
'Area' which returns the area and length and breadth passed as parameters to its constructor.
*/