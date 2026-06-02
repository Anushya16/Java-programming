import java.util.Scanner;
public class Example3
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();//5
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}
		//1 2 3 4 5
		int left=0;
		int right=n-1;//4
		while(left<right){//2<2
		    int temp=arr[left];//2
		    arr[left]=arr[right];
		    arr[right]=temp;
		    left++;//2
		    right--;//2
		}
		System.out.print("Reverse Array:");
		for(int i=0;i<n;i++){
		    System.out.print(arr[i]+" ");
		}
		
	}
}