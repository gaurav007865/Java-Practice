import java.util.LinkedList;

public class A6 {

	public static void main(String[] args) {

		
	LinkedList<String> l = new LinkedList<String>();
	l.add("Red");
	l.add("Green");
	l.add("Black");

	System.out.println(l);
	
	l.addFirst("White");
	l.addLast("Pink");
	
	System.out.println(l);
	}

}
