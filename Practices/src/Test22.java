import java.util.Scanner;

class MyThread extends Thread
{
	Scanner s = new  Scanner(System.in);
	
	public void run()
	{
		int n=10;
//		System.out.println("Enter Number : ");
//		n=Integer.parseInt(s.nextLine());
		for(int i=0;i<n;i++)
		{
			
			System.out.println(i+" "+getName());
		}
		
	}
}
public class Test22 {

	public static void main(String[] args) {
		MyThread m = new MyThread();
		MyThread m1 = new MyThread();
		
		m.start();
		
		System.out.println();
		m1.setName("My ");
		m1.run();
		
		
		
		
	}

}
