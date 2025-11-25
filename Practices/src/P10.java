abstract class My
{
	 abstract void menu();
	 
	
}
class My2 extends My
{

	@Override
	void menu() {
		System.out.println("Hello I am Child ");
	}
	
}


public class P10 {

	public static void main(String[] args) {

		My m1 = new My2();
		m1.menu();
		
		My2 m = new My2();
		m.menu();
	}

}
