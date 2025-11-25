
public class Main11 {

	public static void main(String[] args) 
	{

		String s1=new String("The quick brown fox jumps over the lazy dog");
		String s2=new String("The quick brown fox jumps over the lazy fog");
		String s3="d";
		String s4="f";
		System.out.println("Old String: "+s1);
		System.out.println("New String: "+s1.replace(s3,s4));
		
	}

}
//Original string: The quick brown fox jumps over the lazy dog.
//New String: The quick brown fox jumps over the lazy fog.