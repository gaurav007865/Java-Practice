import java.util.Scanner;

public class P05 {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		int l=6;
//		int m=0;
		
		//System.out.println("Enter Limit : ");
		//l=Integer.parseInt(s.nextLine());
	
		int r[]=new int[l];
		int r1[]={1,2,3,4,5,6};
		//int m=0,l=1;
		for(int i=0;i<l;i++)
		{
			System.out.println("Enter Roll "+(i+1)+" : ");
			r[i]=Integer.parseInt(s.nextLine());
			
			
			for(int j=0;j<l;j++)
			{
				
				
				if(r1[j]==r[i])
				{
					System.out.println("Duplicate Found "+r[i]);
					//System.out.println("Already exists");
					System.out.println("Try other Roll "+(i+1)+" : ");
					r[j]=Integer.parseInt(s.nextLine());
					if(r[i]==r1[j])
					{
						System.out.println("Already Exists Try other Roll "+(i+1)+" : ");
						r[j]=Integer.parseInt(s.nextLine());
						if(r[i]==r1[j])
						{
							r[j]=0;
							System.out.println("This Roll Exists Please try other");
							r[j]=Integer.parseInt(s.nextLine());
							
						}
						
					}
					
					if(r[i]==r1[j])
					{
						r[i]=0;
						System.out.println("Temprerelly Your element is 0 please try later. ");
						
					}
					
					
					
					
				}
				
				
			}
			
			
		}
		
		for(int x:r)
		{
			System.out.println(x);
		}
		
		for(int k=0;k<l;k++)
		{
			if(r[k]==0)
			{
				System.out.println("Index "+k);
				System.out.println("Fill Empty Elements : ");
				r[k]=Integer.parseInt(s.nextLine());
			}
		}
		for(int x:r)
		{
			System.out.println(x);
		}
		
	}

}
