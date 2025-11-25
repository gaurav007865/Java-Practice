import java.util.LinkedList;
public class A9 {

	public static void main(String[] args) {
		
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		
		System.out.println(l);
		
		l.add(1,"White");
		l.add(2, "Pink");
		
		System.out.println(l);
	}

}