import java.util.LinkedList;

public class A11 {

	public static void main(String[] args) {
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("Orange");
		
		for(int i=0;i<l.size();i++)
		{
			System.out.println("Element At Index "+i+" : "+l.get(i));
		}

	}

}
