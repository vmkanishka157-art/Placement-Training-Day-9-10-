class Main5
{
static int i=100;

static void  meth() // user static method
{
System.out.println("i is : " + i);
}
static
{
System.out.println("Static block");
}
public static void main(String args[]) // predefined static method
{
  meth();
}
}
