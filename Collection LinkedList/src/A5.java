import java.util.LinkedList;

public class A5 {

	public static void main(String[] args) {
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("White");
		l.add("Pink");
		
		System.out.println(l);
		
		l.add(1,"Yellow");
		
		System.out.println(l);

	}

}
