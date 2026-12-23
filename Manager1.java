class Emp
{
    void method()
    {
        System.out.println(" From Anonymous class");
    }
}

public class Manager1
{
    public static void main(String[] args)
    {
        new Emp().method(); // No need to create reference variable. but can use only once.
    }
}

