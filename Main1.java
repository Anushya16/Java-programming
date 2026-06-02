interface Animail{
void souund();
}
class Dog implements Animal{
public void sound(){
System.out.println("Bark");
}
}
class Cat implements Animal{
public void souund(){
System.out.println("Meow");
}
}
public class Main1{
public static void main(String[]args){
Dog d = new Dog();
d.sound();
Cat c = new Cat();
c.sound();
}
}