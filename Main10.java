abstract class Emp{
    void display(){
        System.out.println("From Method");
    }
}
class Manager extends Emp{

}


public class Main10 {
   public static void main(String[] args){
    Manager e = new Manager();
    e.display();
   } 
}
// for abstract class we cannot be create object directly it can beextends anothor class and creat object for that