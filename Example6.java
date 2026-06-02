class Example6{
    public static void display(int a){
        if(a==0){
            return;
        }
        System.out.print(a+"");
        display(a-1);
    }
    public static void main(String[] args){
        display(5);
    }
}