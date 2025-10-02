package PatternPg;
public class Demo25 {
	public static void main(String[] args) {
		int i;
		int j;
		int n=5;
		int count=1;
		for(i=1;i<=5;i++)
		{
			for(j=1;j<=5;j++)
			{
				if(count < 10)
				{
					System.out.print("0");
				}
				System.out.print(count+" ");
				count++;			
			}
			System.out.println();
		}
	}
}
//counting of 1 to 25 numbers filled if is there
