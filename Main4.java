class Emp // Emp - name of class
{
int empno; // instance variable
String ename; // instance variable
public Emp() //Default constructor
{
     System.out.println("From Default constructor");
}
public Emp(int empno,String ename)//parametrized constructor
{
    this.empno = empno;
     this.ename = ename;
}
void display(){
    System.out.println(empno);
    System.out.println(ename);
}
} 

public class Main4
{
public static void main(String args[])
{
   Emp e = new Emp();
   e = new Emp(10,"kani");
   e.display();
}
} 