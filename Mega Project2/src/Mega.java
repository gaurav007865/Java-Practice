import java.util.Scanner;
public class Mega 
{

	public static void main(String[] args)
	{	int choice=0;
		int choice1,choice2,choice3;
		int ns=0;
		int x=0;
		int Limit=50;
		int Roll,sroll;
		String nname;
		int paper1;
		int paper2;
		int paper3;
		int seacrch;
		String sname;
		
		Prints p = new Prints();
		
		Scanner s = new Scanner(System.in);
		
		Mstudent m[]= new Mstudent[Limit];
		
		System.out.println("Welcome Student Management System!");
		do
		{
			p.Chart();
			choice = Integer.parseInt(s.nextLine());
			switch(choice)
			{
			case 1:
				System.out.println("Number Of Student: ");
				ns=Integer.parseInt(s.nextLine());
				for(int i=x;i<x+ns;i++)
				{
					m[i]= new Mstudent();
					System.out.println("Student"+(i+1));
					m[i].setstud();
				}
				x=x+ns;
				System.out.println("Record Saved...!");
				
				break;
			case 2:
				System.out.println("Roll:\tName:\tPaper 1:\tPaper 2:\tPaper 3:\tTotal:\t Result: ");
				for(int j=0;j<x;j++)
				{
					m[j].getstud();
					System.out.println();
				}
				System.out.println("All Record Show...!");
				break;
			case 3:
				System.out.println("Delete Reord:");
				System.out.println("Enter Student Roll: ");
				Roll = Integer.parseInt(s.nextLine());
		
				for(int w=0;w<x;w++)
				{
				
					if(Roll==m[w].roll)
					{
						m[w].Delete();
					}
					
					
				}
				
				break;
			case 4:
				System.out.println("Update Student: ");
				System.out.println("Enter Student Roll: ");
				Roll = Integer.parseInt(s.nextLine());
				for(int r=0;r<x;r++)
				{
					if(Roll==m[r].roll)
					{
						m[r].update();
						choice1 =Integer.parseInt(s.nextLine());
						///Update Cases:
						
						switch(choice1)
						{
						case 1:
							System.out.println("Roll no is :"+m[r].roll+" Current Name Is:"+m[r].name);
							s.nextLine();
							System.out.println("Enter new Name: ");
							nname =s.nextLine();
							
							System.out.println("Do you really want to chnage"+m[r].name+ "to?"+nname+ "(y/n)");
							choice2 = Integer.parseInt(s.nextLine());
							if(choice2==1)
							{
								m[r].name=nname;	
							}
							else
							{
								System.out.println("Cancelled!");
							}
							
							break;
						case 2:
							System.out.println("Roll no is :"+m[r].roll+" Current Name Is:"+m[r].name);
							System.out.println("Enter Paper 1: ");
							paper1 =Integer.parseInt( s.nextLine());
							System.out.println("Do you really want to chnage" +m[r].p1+ "to?" +paper1+ "(y/n)");
							choice2 = Integer.parseInt( s.nextLine());
							if(choice2==1)
							{
								m[r].p1=paper1;
							}
							
							
							break;
						case 3:
							System.out.println("Roll no is :"+m[r].roll+" Current Name Is:"+m[r].name);
							System.out.println("Enter Paper 2: ");
							paper2 =Integer.parseInt( s.nextLine());
							System.out.println("Do you really want to chnage" +m[r].p2+ "to?" +paper2+"(y/n)");
							choice2 =Integer.parseInt( s.nextLine());	
							if(choice2==1)
							{
								m[r].p2=paper2;
							}
							
							
							
							break;
						case 4:
							System.out.println("Roll no is :"+m[r].roll+" Current Name Is:"+m[r].name);
							System.out.println("Enter Paper 3: ");
							paper3 =Integer.parseInt( s.nextLine());
							System.out.println("Do you really want to chnage" +m[r].p3+ "to?" +paper3+ "(y/n)");
							choice2 = Integer.parseInt( s.nextLine());
							if(choice2==1)
							{
								m[r].p3=paper3;
							}
							
							break;
						}
						
						////
						
					}
				}
				
				break;
			case 5:
				
				///Search Cases:
				System.out.println("1 Search By Name");
				System.out.println("2 Search By Roll");
				
				System.out.println("Enter Your Choice: ");
				choice3 =Integer.parseInt(s.nextLine());
				switch(choice3)
				{
				case 1:
					System.out.println("Search Student: ");
					
					System.out.println("Enter student name: ");
					sname= s.nextLine();
					
					for(int q=0;q<x;q++)
					{
					
						if(sname.equals(m[q].name))
						{
							m[q].getstud();
							System.out.println("Record Showed!");
						}
						
					}
					break;
				case 2:
					System.out.println("Search Student: ");
					System.out.println("Enter student roll: ");
					sroll = Integer.parseInt(s.nextLine());
					for(int l=0;l<x;l++)
					{
					
						if(sroll==m[l].roll)
						{
							m[l].getstud();
							System.out.println("Record Showed!");
						}
						
					}
					break;
					default:
						System.out.println("Invalid!");
						break;
				}
				
				
				break;
				default:
					if(choice>=1)
					{
						System.out.println("Invalid Choice! Please Re-enter.");	
					}
					else
					{
						System.out.println("Closed!");
					}
					break;
			
			}
		}
		while(choice!=0);
		
		
		
		
		
		
	}
}




