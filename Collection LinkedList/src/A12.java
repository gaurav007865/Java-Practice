import java.util.LinkedList;

public class A12 {

	public static void main(String[] args) {
		
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("Orange");
		
		System.out.println(l);
		
		l.remove("Black");
		
		System.out.println(l);
		
	}

}
