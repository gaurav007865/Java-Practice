
public class Main13 {

	public static void main(String[] args) 
	{

		String s1=new String("The quick brown fox jumps over the lazy dog.");

		System.out.println("Old String: "+s1);
		
		System.out.println("New String: "+s1.substring(10, 24));
		
	}

}
//Sample Output:
//
//old = The quick brown fox jumps over the lazy dog.
//new = brown fox jumps