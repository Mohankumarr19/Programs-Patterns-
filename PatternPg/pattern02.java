package PatternPg;
import java.util.Scanner;
public class pattern02 {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int n=5;
		int i;
		int j;	
		//int count=1;
		for(i=1;i<=n;i++)
		{
			//int count=i;                //count=i not count=1
			for(j=1;j<=(n-i)+1;j++)
			{
				
					//System.out.print(count++ +" ");
				System.out.print((i+j)-1+" ");
				
						
			}
			System.out.println();
	     }
	}
}
//output:
//1 2 3 4 5 
//2 3 4 5 
//3 4 5 
//4 5 
//5 
