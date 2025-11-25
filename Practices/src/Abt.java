class Sanjay
{
void san()
{
	System.out.println("sanjay call now");
}
	
}
class Shital extends Sanjay
{
	void shi()
	{
		System.out.println("shital call now");
	}
}
 
public class Abt {

	public static void main(String[] args) {
		
//		Sanjay s=new Shital();
//		s.san();
		Sanjay s2=new Shital();
		s2.san();
		Shital s1=(Shital)s2;
		s1.shi();
	}

}
