class Example7{
    int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*factorial(n- 1);
    }
    public static void main(String[]args){
        
        Main obj = new Main();
        int result = obj.factorial(5);
        System.out.println("Factorial = "+result);
        
    }
}