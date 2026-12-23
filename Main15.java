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
class C //same package non sub class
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
public class Main15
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
    }
}//why here private is command line means with same package but subclass not access private remaining all are access
