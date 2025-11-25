import java.util.LinkedList;

public class A13 {

	public static void main(String[] args) {
		
		
		LinkedList<String> l = new LinkedList<String>();
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("Orange");
		
		System.out.println(l);
		System.out.println("First : "+l.removeFirst());
		System.out.println("Last : "+l.removeLast());
		System.out.println(l);
	}

}
