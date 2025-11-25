import java.util.ArrayList;

public class A2 {

	public static void main(String[] args) {

		
		ArrayList<String> al = new  ArrayList<String>();
		al.add("Red");
		al.add("Green");
		al.add("Orange");
		al.add("White");
		al.add("Black");
		
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
	}

}
