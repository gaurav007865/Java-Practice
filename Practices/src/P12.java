class MyException23 extends Exception
{
	
	public MyException23() {
		super();
		
	}
	public MyException23(String s) {
			super(s);
	}
}
public class P12 {

	public static void main(String[] args) throws MyException23  {
		try
		{
			int a=20;
			if(a>=18)
			{
				System.out.println("Welcome User");
			}
			else
			{
				throw new MyException23("User Under Age");
				
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		finally
		{
			System.out.println("End");
		}


	}
	
}
