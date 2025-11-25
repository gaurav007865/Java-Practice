class Test04
{
	protected
	void setf()
	{
		
		System.out.println("Hello Student");
	}
	public
	void getf()
	{
		System.out.println("Hello Teacher");
	}
	
}
class T extends Test04
{

	
}
public class Data_Hiding
{

	public static void main(String[] args) 
	{
		T t = new T();
		t.setf();
		t.getf();
		

	}

}
