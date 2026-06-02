import java.util.Scanner;
public class Example4
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]={1,2,3,4,5};
		int a=1;
		int b=0;
		int c=0;
		
		
		for(int i=0;i<5;i++){
		    a=a*arr[i];
		    b=b+arr[i];
		    c=a-b;
		}
		System.out.print(c);
	}
}
		
		