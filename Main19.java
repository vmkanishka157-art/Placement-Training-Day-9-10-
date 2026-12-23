import pack1.D;
class A
{
    int def1=100;
    private int pri1=100;
    protected int pro1=100;
    public int pub1=100;
    void displayA()
    {
        System.out.println("Default : " + def1);
        System.out.println("Private : " + pri1);
        System.out.println("Protected : " + pro1);
        System.out.println("Public : " + pub1);
    }
}
class B extends A
{

    void displayB()
    {
        System.out.println("Default : " + def1);
        //System.out.println("Private : " + pri1);//error
        System.out.println("Protected : " + pro1);
        System.out.println("Public : " + pub1);
    }
}
class C
{

    void displayC()
    {
        A obj = new A();
        System.out.println("Default : " +obj.def1);
        //System.out.println("Private : " + pri1);//error
        System.out.println("Protected : " + obj.pro1);
        System.out.println("Public : " + obj.pub1);
    }
}
class E extends D{
 void displayE()//different package sub class
    {
        //System.out.println("Default : " + def2);
        //System.out.println("Private : " + pri1);//error
        //System.out.println("Protected : " + pro2);
        System.out.println("Public : " + pub2);
    }
}
class F// same package non sub class
{
    
    void displayF()
    {
      D objd = new D();
        System.out.println("Default : " +objd.def2);
        //System.out.println("Private : " + pri1);//error
        System.out.println("Protected : " + objd.pro2);
        System.out.println("Public : " + objd.pub2);
    }
}

public class Main19
{
    public static void main(String args[])
    {
        System.out.println("..............A Class...........");
        A a=new A();
        a.displayA();
        System.out.println(".......B Class........");
        B b = new B();
        b.displayB();
        System.out.println(".......C Class........");
        C c = new C();
        c.displayC();
        System.out.println(".......E Class........");
        E e = new E();
        e.displayE();
         System.out.println(".......F Class........");
        F f = new F();
        f.displayF();

        
    }
}
