 final class Test03
{
//	 Test03()
//	 {
//		 i=0;
//	 }
	 static
	 {
		 i=0;
	 }
	final static int i;
	
	 void setf(int i)
	{
		i=i;
		System.out.println("Hello Student "+i);
	}
	 void getf()
	{
		System.out.println("Hello Teacher");
	}
}
//class S extends Test03
//{
//	
//}
public class Final_Use {

	public static void main(String[] args) {
//S s=new S();
//s.setf();
//s.getf();
		Test03 t = new Test03();
		t.setf(200);
		t.getf();
		//System.out.println(Test03.i);
System.out.println();

	}

}
