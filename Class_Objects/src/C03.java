class Student01
{
	String ph="1234567891";
	String name="Sam";
	int roll=12;
	void setf()
	{
		System.out.println("Phone no: "+ph+"\nName: "+name+"\nRoll: "+roll);	
	}
	void setf2()
	{
	String ph="9876543219";
	String name="John";
	int roll=13;
		
		System.out.println("Phone no: "+ph+"\nName: "+name+"\nRoll: "+roll);
	}	
}
public class C03 {
	public static void main(String[] args) 
	{
		Student01 s=new Student01();
		Student01 s1=new Student01();
		
		s.setf();
		System.out.println();
		s1.setf2();	
	}
}
/*
Assign and print the roll number
, phone number and address of two students having names 
"Sam" and "John" respectively by creating two objects of class 'Student'.


*/