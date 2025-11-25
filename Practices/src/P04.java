class Test6
{	int a=10;
	//Test6 t=new Test6();

	public Test6() {
		this(2);
		System.out.println("Hello Gauav");
		// TODO Auto-generated constructor stub
	}
	Test6(int b)
	{
		
		this.a=b;
		System.out.println("Bye");
		
	}
	
	
	int s1()
	{	
		System.out.println("Hell Sanjay "+a);
		return this.a=12;
		
		
		
	}
	
	
	
}
class Bw extends Test6
{
	
	void D()
	{
		super.s1();
	}
}
public class P04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test6 t=new Test6();
		t.s1();
		System.out.println(t.s1());

	}

}
