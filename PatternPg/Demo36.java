package PatternPg;
public class Demo36 {
	public static void main(String[] args) {
		int i;
		int j;
		int n=5;		
		for(i=1;i<=5;i++)
		{
			for(j=1;j<=i;j++)
			{
				if(j==1 || i==5 || i==j)
				{
					System.out.print("*"+" ");
				}
				else
				{
					System.out.print("  ");
				}	
							
			}
			System.out.println();		
		}
	}
}
//Hollow right angled triangle pattern
