import java.util.LinkedList;

public class A7 {

	public static void main(String[] args) {

		LinkedList<String> l =new LinkedList<String>();
		l.add("Red");
		l.add("Green");
		l.add("Black");
		
		System.out.println(l);
		
		l.addFirst("Pink");
		
		System.out.println(l);

	}

}
