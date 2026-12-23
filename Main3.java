
class Emp // Emp - name of class
{
int empno = 1001; // instance variable
String ename = "XYZ"; // instance variable

} 

public class Main3
{
public static void main(String args[])
{
   Emp e = new Emp();
   System.out.println(e);
   System.out.println(e.empno);
   System.out.println(e.ename);
   System.out.println(e);  
System.out.println(new Emp().empno);
System.out.println(new Emp().ename);
System.out.println(new Emp());
}
} 
