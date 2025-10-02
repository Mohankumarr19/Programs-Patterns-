package PatternPg;
public class Demo37 {
	public static void main(String[] args) {
		int i;
		int j;
		int n=5;
		int k;	
		for(i=1;i<=5;i++)
		{
			for(k=1;k<=n-i;k++)
			{
				System.out.print(" ");
			}
			for(j=1;j<=i;j++)
			{
				if(j==1 || i==5 || i==j)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}		
			}
			System.out.println();	
		}
	}
}
// reverse right angled triangle with hollow