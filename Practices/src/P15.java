import java.util.Scanner;

class Addn 
{
	public Addn() {
		
	}
	double a,b,c,d,e,f,g,h;//For input
	double i,j;
	void add(double a,double b)
	{
		this.a=a;
		this.b=b;
		this.a+=this.b;
		System.out.println("Addition is : "+this.a);
	}
	
	void sub(double c,double d)
	{
		this.c=c;
		this.d=d;
		this.c-=this.d;
		System.out.println("Subtraction is : "+this.c);
	}
	
	void div(double e,double f)
	{
		this.e=e;
		this.f=f;
//		this.e/=this.g;
		i=this.e/this.f;
		
		System.out.println("Division is : "+this.i);
		
	}
	
	void mul(double g,double h)
	{
		
		this.g=g;
		this.h=h;
//		this.g*=this.h;
		j=this.g*this.h;
		System.out.println("Multiplication is : "+this.j);
	}

	

	
}


public class P15 {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		Addn a1 = new Addn();

		int choice;
		double a,b,c,d,e,f,g,h;
		
		
		do
		{
			System.out.println();
			System.out.println("1. Addition ");
			System.out.println("2. Subtraction");
			System.out.println("3. Division ");
			System.out.println("4. Multiplication");
			System.out.println("Enter Your Choice : ");
		choice=Integer.parseInt(s.nextLine());
		switch(choice)
		{
		case 1:
			System.out.println("|| Addition ||");
			System.out.println("Enter Number 1 : ");
			a=Double.parseDouble(s.nextLine());
			System.out.println("Enter Number 2 : ");
			b=Double.parseDouble(s.nextLine());
			a1.add(a,b);
			break;
		case 2:
			System.out.println("|| Subtraction ||");
			System.out.println("Enter Number 1 : ");
			c=Double.parseDouble(s.nextLine());
			System.out.println("Enter Number 2 : ");
			d=Double.parseDouble(s.nextLine());
			a1.sub(c,d);
			break;
		case 3:
			System.out.println("|| Division ||");
			System.out.println("Enter Number 1 : ");
			e=Double.parseDouble(s.nextLine());
			System.out.println("Enter Number 2 : ");
			f=Double.parseDouble(s.nextLine());
			a1.div(e,f);
			break;
		case 4:
			System.out.println("|| Multiplication ||");
			System.out.println("Enter Number 1 : ");
			g=Double.parseDouble(s.nextLine());
			System.out.println("Enter Number 2 : ");
			h=Double.parseDouble(s.nextLine());
			a1.mul(g,h);
			break;
		case 0:
			System.out.println("|| Exit ||");
			break;
			default:
				System.out.println("Invalid Choice..!");
				break;
		}
		}while(choice!=0);
	}

}
