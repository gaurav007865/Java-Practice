import java.util.Scanner;
class Mstudent 
{
	int roll,p1,p2,p3,result;
	String name="Not Set Yet";
	int choiceee;
	
	Scanner s1 = new Scanner(System.in);
	
	void setstud()
	{
		
		System.out.println("Enter Roll: ");
		roll= Integer.parseInt(s1.nextLine());
		
		System.out.println("Enter Name: ");
		name= s1.nextLine();
		
		System.out.println("Enter Paper 1 Marks: ");
		p1=s1.nextInt();
		
		System.out.println("Enter Paper 2 Marks: ");
		p2=s1.nextInt();
		
		System.out.println("Enter Paper 3 Marks: ");
		p3=s1.nextInt();
		
	}
	void Rsult()
	{
		result= p1+p2+p3;
		if(p1>=35)
		{
			if(p2>=35)
			{
				if(p3>=35)
				{
					System.out.println("Pass");
				}
				else
				{
					System.out.println("Fail");
				}
			}
			else
			{
				System.out.println("Fail");
			}
		}
		else
		{
			System.out.println("Fail");
		}
	}
	
	void update()
	{
		System.out.println("Update: ");
		System.out.println("1. Name");
		System.out.println("2. Paper1");
		System.out.println("3. paper2");
		System.out.println("4. paper3");
		System.out.println("Enter your Choice: ");
	}
	
	
	
	
	
	void Delete()
	{
		System.out.println("Do You really want to delete this record? (y/n):");
		choiceee = s1.nextInt();
		if(choiceee==1)
		{
			roll=p1=p2=p3=result=0;
			name=null;
			System.out.println("Record Deleted!");
		}
		else if(choiceee==0)
		{
			System.out.println("No Record Deleted!");
		}
	}
	void getstud()
	{
		//System.out.println("Roll:\tName:\t\tPaper 1:\t\tPaper 2:\t\tPaper 3:\t\tTotal:\t\tResult: ");
		if(roll!=0)
		{
			System.out.print(+roll+" \t"+name+"      \t"+p1+"          \t"+p2+"            \t"+p3+"\t\t"+result+"\t\t");Rsult();	
		}
		
		//System.out.println("Roll:"+roll+"\nName:"+name+"\nPaper 1:"+p1+"\nPaper 2:"+p2+"\nPaper 3:"+p3+"\nTotal:"+result+"\nResult:");
		//System.out.print(+roll+"\n"+name+"\n"+p1+"\n"+p2+"\n"+p3+"\n"+result+"\n");Rsult();

	}
	
	
}
