package PatternPg;
public class pattern04 {
	public static void main(String[] args) {
		int n=5;
		int i;
		int j;	
		for(i=1;i<=n;i++)
		{
			for(j=1;j<=(2*i)-1;j++)
			{
					System.out.print("*"+" ");		
	        }
			System.out.println();
	   }
	}
}
//output
//* 
//* * * 
//* * * * * 
//* * * * * * * 
//* * * * * * * * * 