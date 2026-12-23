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
public class Main18
{
    public static void main(String args[])
    {
        A a=new A();
        a.displayA();
    }
}

