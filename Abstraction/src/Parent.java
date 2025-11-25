abstract class Parent 
{
   void message()
  {
	  System.out.println("I am Parent");
  }
	
}
class Child extends Parent
{

	@Override
	void message() {
System.out.println("This is First Class");		
	}
	
}
class Child2 extends Parent
{

	@Override
	void message() {
System.out.println("This is Second Class");		
	}
	
}

