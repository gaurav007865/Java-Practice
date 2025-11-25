import java.util.LinkedList;

public class A3 {

	public static void main(String[] args) {
	
		LinkedList<String> l = new LinkedList<String>();
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("White");
		l.add("Pink");
		
		System.out.println(l);
		
		for(int i=1;i<l.size();i++)
		{
			System.out.println(l.get(i));
		}

	}

}
