
public class Main12 {

	public static void main(String[] args)
	{
		String s1=new String("The quick brown fox jumps over the lazy dog.");
		String s2=new String("fox");
		String s3=new String("cat");
		
		System.out.println("Old String: "+s1);
		System.out.println("New String: "+s1.replace(s2, s3));
		
	}

}
//Sample string : "The quick brown fox jumps over the lazy dog."
//
//In the above string replace all the fox with cat.
//
//Sample Output:
//
//Original string: The quick brown fox jumps over the lazy dog.
//New String: The quick brown cat jumps over the lazy dog.