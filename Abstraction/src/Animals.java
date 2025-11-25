abstract class Animals
{
	abstract void cats();
	abstract void dogs();
}
class Cats extends Animals
{

	@Override
	void cats() {
		System.out.println("Cats meow meow");		
	}

	@Override
	void dogs() {
		// TODO Auto-generated method stub
		
	}

	
	
}
class Dogs extends Animals
{

	@Override
	void cats() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void dogs() {
		System.out.println("Dogs bhaoo bhaoooooo");
	}
	
}
