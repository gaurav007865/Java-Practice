abstract class A//Abstract class ka object nhi ban skta
{
	abstract void A1();
}
class B extends A
{

	@Override
	void A1() 
	{
		System.out.println("Hello I am Class B ");
	}
	
}
class C extends A
{

	@Override
	void A1()
	{
System.out.println("I am C class");
		
	}
	
}


public class Abstract_Cls {

	public static void main(String[] args) {

		
		B b = new B();
		b.A1();
		
		C c = new C();
		c.A1();
	}

}
