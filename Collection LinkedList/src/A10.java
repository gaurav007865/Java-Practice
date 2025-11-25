import java.util.LinkedList;

public class A10 {

	public static void main(String[] args) {
		
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("Orange");
		
		System.out.println(l);
		
		System.out.println("First Index : "+l.getFirst());
		
		System.out.println("Last Index : "+l.getLast());

	}

}
