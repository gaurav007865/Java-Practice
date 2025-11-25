import java.util.ArrayList;

public class A3 {

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<String>();
		al.add("Red");
		al.add("Green");
		al.add("Orange");
		al.add("White");
		al.add("Black");
		
		System.out.println(al);
		
		al.add(0,"Pink");
		System.out.println(al);
		

		
	}

}
