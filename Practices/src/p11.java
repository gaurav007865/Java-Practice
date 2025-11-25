interface My1
{
	void menu();
	
}
interface My02
{
	void menu2();
}
class Child implements My1,My02
{

	@Override
	public void menu2() {
		System.out.println("I am Menu 2");
	}

	@Override
	public void menu() {
		System.out.println("I am Main  Menu");
		
	}
	
}
public class p11 {

	public static void main(String[] args) {
		Child c = new Child();
		c.menu();
		c.menu2();
		
	}

}
