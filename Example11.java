public class Main()
{
	Main(int a){
		System.out.println("The value of a integer is "+a);
	}
	Main(){
		System.out.println("The value of a character is");
	}
	public static void main(String[]args){
		Main obj=new Main(5);
		Main obj1=new Main('D');
	}
}
