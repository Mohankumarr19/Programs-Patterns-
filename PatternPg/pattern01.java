package PatternPg;
public class pattern01 {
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
					System.out.print(j+" ");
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
//Right angled  hollow triangle pattern to print common elements in column wise use j   and row wise use   i