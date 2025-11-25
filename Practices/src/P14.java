class Shahu extends Thread
{
	@Override
	public void run() {
		
		for(int i=0;i<10;i++)
		{
			System.out.println(i+" "+getName());
			try {
				sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	
}

public class P14 {

	public static void main(String[] args) throws InterruptedException {

		
		Shahu s = new Shahu();
		Shahu s1 = new Shahu();
		Shahu s3 = new Shahu();
		
		s.setName("Sanjay");
		s1.setName("Gaurav");
		s3.setName("Nikhil");
//		Thread.yield();
//		s.start();
		
//		s.join();
		s.setPriority(Thread.MAX_PRIORITY);
		s1.setPriority(Thread.MIN_PRIORITY);
		s3.setPriority(Thread.NORM_PRIORITY);
		
		s.start();
		s1.start();
		s3.start();
		
		
	}

}
/*
 start 
 run
 sleep
 join
 isalivesetpriority 
 
 */
