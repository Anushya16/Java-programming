import java.util.Scanner;
class Example5{
      public static void main(String []args)
	  {
		  Scanner sc=new Scanner(System.in);
		  int n=sc.nextInt();
		  char arr[]=new char[n];
		  
		  int pos=0;
		  int sum=0;
		  
		  for(char c:arr){
			  pos+=1;
			  sum+=pos;
		    }
             System.out.println(sum);
	    }
    } 		
		  

