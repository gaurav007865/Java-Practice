abstract class Const 
{
public Const() {
	System.out.println("This is constructor of abstract class");
}

abstract void a_method();

void na_method()
{
	System.out.println("This is a normal method of abstract class");
}
	
}
class N extends Const
{

	@Override
	void a_method() {

		System.out.println("This is abstract method");
		
	}
	
}
