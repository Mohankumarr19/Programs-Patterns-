package PatternPg;
public class pattern05 {
	public static void main(String[] args) {
		int n=5;
		int i;
		int j;	
		for(i=1;i<=n;i++)
		{
			for(j=1;j<=(2*i)-1;j++)
			{
					System.out.print(j+" ");		
	        }
			System.out.println();
	   }
	}
}
//output
//1 
//1 2 3 
//1 2 3 4 5 
//1 2 3 4 5 6 7 
//1 2 3 4 5 6 7 8 9 
