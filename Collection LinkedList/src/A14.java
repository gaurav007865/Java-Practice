import java.util.LinkedList;

public class A14 {

	public static void main(String[] args) {

		LinkedList<String> l = new LinkedList<String>();
		
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("Orange");
		
		System.out.println(l);
		
		l.removeAll(l);
		System.out.println(l);
	}

}
