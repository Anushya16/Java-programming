import java.util.Scanner;
class Example2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={12,23,7,15,1};
        for(int i=0;i<5;i++)
        {
            if(arr[i]==7)
            {
                System.out.print(i);
            }
        }
    }
}