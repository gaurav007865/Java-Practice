class Student
{
	String name="john";
	int roll=2;
	void show()
	{
		System.out.println("Name: "+name+"\nRoll: "+roll);
	}
	
}


public class C02 {

	public static void main(String[] args)
	{
		Student s = new Student();
		s.show();

		
	}

}
/*
2. Create a class named 'Student' with String variable 'name' and integer variable 'roll_no'.
 Assign the value of roll_no as '2' and that of name as "John" by creating an object of the class Student.
*/