


public class Main {

	public static void main(String[] args)
	{

		Operation op[]=new Operation[2];
		for(int i=0;i<op.length;i++)
		{
			op[i]=new Operation();
			System.out.println("Student "+(i+1));
			op[i].setf();
		}
		for(int j=0;j<op.length;j++)
		{
			System.out.println();
			op[j].getf();
		}
	}

}
/*
 2. Write a program to print the 
 roll number and average marks of 8 students 
 in three subjects (each out of 100).
  The marks are entered by user.
 */

