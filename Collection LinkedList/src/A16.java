import java.util.LinkedList;

public class A16 {

	public static void main(String[] args) {
		LinkedList<String> l = new LinkedList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Black");
		l.add("Pink");
		l.add("orange");
		System.out.println("List Before Shuffle : "+l);
		int j=0;
		for(int i=l.size();i>=j;i--)
		{
			
			System.out.print(l.get(i));
			
		}
		System.out.println("End.");

	}

}
