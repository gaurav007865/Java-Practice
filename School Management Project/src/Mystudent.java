import java.util.Scanner;

public class Mystudent 
{	int choice,roll;
	String ID,Password,Name,S_Name,F_Name,C_Name;
	String U_ID,U_Password,U_Name,U_S_Name,U_F_Name,U_C_Name;
	
Scanner s3=new Scanner(System.in);



public Mystudent() {}



public Mystudent(int sn) {
	ID="s"+sn;
	Password=ID;
	roll=100+sn;
	
	Name="Student"+sn;
	S_Name="Student"+sn;
	F_Name="Father"+sn;
	C_Name="codeline";
	System.out.println("Student Added Successfully....");
}
static void menu()
{
	System.out.println("1. ADD");
	System.out.println("2. UPDATE");
	System.out.println("3. DELETE");
	System.out.println("4. SHOW");
	System.out.println("0. BACK MENU");
	System.out.println("Enter Choice : ");
}
static void menu2()
{
	System.out.println("1. ID : ");
	System.out.println("2. Password : ");
	System.out.println("3. Name : ");
	System.out.println("4. Surname : ");
	System.out.println("5. Father Name : ");
	System.out.println("6. Class : ");
	System.out.println("Enter Choice : ");
}
void Add()
{	
	
	
	System.out.println("ENTER Student ID :");
	ID=s3.nextLine();
	System.out.println("ENTER Password :");
	Password=s3.nextLine();
//	System.out.println("Roll : ");
//	Roll=Integer.parseInt(s3.nextLine());
	System.out.println("ENTER Student Name :");
	Name=s3.nextLine();
	System.out.println("ENTER Surname : ");
	S_Name=s3.nextLine();
	System.out.println("ENTER Father Name : ");
	F_Name=s3.nextLine();
	System.out.println("ENTER Class : ");
	C_Name=s3.nextLine();
	System.out.println("Student Added Successfully....");
	
}
void Update()
{
	
		
	choice=Integer.parseInt(s3.nextLine());
	switch(choice)
	{
	case 1:
		System.out.println("Enter New ID : ");
		U_ID=s3.nextLine();
		ID=U_ID;
		System.out.println("ID Update Successfully...");
		break;
	case 2:
		System.out.println("Enter New Password : ");
		U_Password=s3.nextLine();
		Password=U_Password;
		System.out.println("Password Update Successfully...");
		break;
	case 3:
		System.out.println("Enter New Name : ");
		U_Name=s3.nextLine();
		Name=U_Name;
		System.out.println("Name Update Successfully...");
		break;
	case 4:
		System.out.println("Enter New Surname : ");
		U_S_Name=s3.nextLine();
		S_Name=U_S_Name;
		System.out.println("Surname Update Successfully...");
		break;
	case 5:
		System.out.println("Enter New Father Name : ");
		U_F_Name=s3.nextLine();
		F_Name=U_F_Name;
		System.out.println("Father Name Update Successfully...");
		break;
	case 6:
		System.out.println("Enter New Class : ");
		U_C_Name=s3.nextLine();
		C_Name=U_C_Name;
		System.out.println("Class Update Successfully...");
		break;
		default:
			System.out.println("Invalid Choice..!");
			break;
		
	}
	
}
void Show()
{
	if(ID!=null)
	{
	System.out.println("ID : "+ID);
	System.out.println("Password : "+Password);
	//System.out.println("Roll : ");
	System.out.println("Name : "+Name);
	System.out.println("Surname : "+S_Name);
	System.out.println("Father Name : "+F_Name);
	System.out.println("Class : "+C_Name);
	}
}



static	void Result_Menu()
{
	System.out.println("1. SEARCH");
	System.out.println("2. SHOW");
	System.out.println("3. EDIT");
	System.out.println("0. BACK MENU");
	System.out.println("Enter Choice : ");
}
void Result_Page()
{
	
	
}

	
}
/*
<Admin Portal>
Result SECTION
1. SEARCH 
2. SHOW
3. EDIT
0. BACK MENU


CHOICE: 1

ENTER Student ID : 201

 ************************RESULT **************************
 COLLEGE: Asterisc higher university, Nagpur 
 NAME: Ram Sharma      FATHER NAME: Shayam Sharma 
 ROLL NUMBER: AST201
------------------------------------------------------------------------------------------
 SUBJECTS     INTERNAL     ON PAPER              TOTAL 
------------------------------------------------------------------------------------------
 MA-102             15                     40                         55 
 EN-102              12                     36                         48 
 CS-111              16                     48                         64 
 HS-107              20                     49                         69 
 MT-101              12                     39                         51 
------------------------------------------------------------------------------------------
            TOTAL MARKS: 356    RESULT: PASS 
 
	
	
	
	
	


*/