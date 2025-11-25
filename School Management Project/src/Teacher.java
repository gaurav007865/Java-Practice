import java.util.Scanner;

public class Teacher
{
	String id,password,name;
	//String subject="Not Set Yet";
	 String T_Subject="Not Set";
	String U_ID,U_Name,U_Subject;
	//String R_Name,R_Username,R_Password;
	//Auto generate Data members
	String generate="Not Set Yet";
	String Company="AST";
	int Increase=100;
	int internal,external;
	static int Roll=100;
	
	
	
	double salary=0,U_Salary;
	int student,U_Student;
	int choice;
	Scanner s2=new Scanner(System.in);
	
	String subArray[]={"CS-101","MT-101","HS-101","BS-101","AB-101"};
	
	
	public Teacher(){}
	
	
	public Teacher(int tn) {
		super();
		T_Subject=subArray[tn];
		id=Integer.toString(100+tn);
		password=id;
		name="Teacher "+tn;
		salary=10000;
		student=5;
		
	}
	static void Teachersection()
	{
		System.out.println("<Admin Portal>");
		System.out.println("Teacher SECTION");
		System.out.println("1. ADD");
		System.out.println("2. UPDATE");
		System.out.println("3. DELETE");
		System.out.println("4. SHOW");
		System.out.println("5. SALARY");
		System.out.println("6 SHOW All teacher");
		System.out.println("0. BACK MENU");
		System.out.println("Enter Choice: ");
	}
	static void Upcase()
	{
		System.out.println("1. ID");
		System.out.println("2. Name");
		System.out.println("3. Subject");
		System.out.println("4. Student");
		System.out.println("5. Salary");
		System.out.println("Choice: ");
	}
	
	
	void Add()
	{	
		System.out.println("Enter ID : ");
		id=s2.nextLine();
		System.out.println("Enter Password: ");
		password=s2.nextLine();
		System.out.println("EMPLOYEE DETAILS");
		System.out.println("Enter Name: ");
		name=s2.nextLine();
		System.out.println("SUBJECT : ");
//		System.out.println("Enter Subject: ");
//		subject=s2.nextLine();
		System.out.println("Salary: "+salary);
		System.out.println("Enter Students: ");
		student=Integer.parseInt(s2.nextLine());
//		System.out.println("Enter Salary: ");
//		salary=Double.parseDouble(s2.nextLine());
		
		
	}
	 static void After_Login()
	{
		//System.out.println("Subject : "+subject);
		System.out.println("1. Select Subject");
		System.out.println("2. Add Marks");
		System.out.println("3. Result");
		System.out.println("0. LOGOUT");
		System.out.println("CHOICE : ");
	}
	static void subjects()
	{
		
		System.out.println("1) MA-102 ");
		System.out.println(" 2) EN-102");
		System.out.println(" 3) CS-111");
		System.out.println(" 4) HS-107");
		System.out.println("5) MT-101");
		System.out.println("Choice : ");
	}
	
	 void subject(String sub)
	{
		System.out.println("--"+sub+"--");
		T_Subject=sub;
		System.out.println("OK Subject Selected...");
	}
	static void Add_Marks_Menu()
	 {
		 System.out.println("<Teacher Portal>");
		 System.out.println("ADD MARKS SECTION");
		 System.out.println("1. Add");
		 System.out.println("2. Update");
		 System.out.println("0. BACK MENU");
		 System.out.println("CHOICE: ");
		 //System.out.println("ok..");
		 
	
	 }
	void Add_Marks()
	{
		System.out.println("Roll No. : "+Roll);
		System.out.println("Internal 20 out of  : ");
		internal=Integer.parseInt(s2.nextLine());
		System.out.println("On Paper 80 out of : ");
		external=Integer.parseInt(s2.nextLine());
		Roll++;
	
	}
	
	void Salary()
	{
		System.out.println("Enter Salary: ");
		salary=Double.parseDouble(s2.nextLine());
	}
	void update()
	{
		choice=Integer.parseInt(s2.nextLine());
		switch(choice)
		{
		
		case 1:
			System.out.println("--UPDATE ID--");
			System.out.println("Enter New ID: ");
			U_ID=s2.nextLine();
			id=U_ID;
			break;
		case 2:
			System.out.println("--UPDATE NAME--");
			System.out.println("Enter New Name: ");
			U_Name=s2.nextLine();
			name=U_Name;
			break;
		case 3:
			/*System.out.println("--UPDATE SUBJECT--");
			System.out.println("Enter New Subject: ");
			U_Subject=s2.nextLine();
			subject=U_Subject;*/
			break;
		case 4:
			System.out.println("--UPDATE STUDENT--");
			System.out.println("Enter New Students: ");
			U_Student=Integer.parseInt(s2.nextLine());
			student=U_Student;
			break;
		case 5:
			System.out.println("--UPDATE SALARY--");
			System.out.println("Enter New Salary: ");
			U_Salary=Double.parseDouble(s2.nextLine());
			salary=U_Salary;
			
		}
	}
	void show()
	{
		if(id!=null)
		{
			System.out.println("ID: "+id);
			System.out.println("Name: "+name);
			System.out.println("Subjects: "+T_Subject);
			System.out.println("Student: "+student);
			System.out.println("Salary: "+salary);		
		}
		
	}
	
}
