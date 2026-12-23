class Dept{
    private static String msg =  "Static msg";
    private static String msg1 =  "Non static and Static msg";
    public static class Manager// static inner class
    {
        public void PrintMessage(){
            System.out.println(msg + "From manager");

        }
    }
    public class Emp // concrete inner classs
    {
        public void display(){
            System.out.println(msg + "from Emp");
            System.out.println(msg1 + "from Emp");// error because of non static variable

    }
}
}
public class Main14 {
    public static void main(String[] args){
        Dept.Manager m = new Dept.Manager();
        m.PrintMessage();
        Dept d = new Dept();
        Dept.Emp e = d.new Emp();
        e.display();
    }
}





// we can use a static class should be as a inner class static class is not not outer class it should not have
