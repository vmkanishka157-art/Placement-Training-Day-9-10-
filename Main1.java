import java.util.*;
class Emp{
    int eno,sal;
    String ename;
    void input(int e ,int s,String na){
        eno = e;
        sal = s;
        ename = na;
    }
    void display(){
        System.out.println("Emp no : "+eno);
        System.out.println("Emp sal : "+sal);
        System.out.println("Emp name : "+ename);
    }
}
public class Main1 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no :");
        int n = sc.nextInt();
        sc.nextLine();
        Emp  e[] = new Emp[n];
        for(int i = 0; i <n;i++){
            System.out.println("Enter name : ");
            String na = sc.nextLine();
            
            System.out.println("Enter regno : ");
            int r = sc.nextInt();
            System.out.println("Enter salary : ");
            int s = sc.nextInt();
            e[i] = new Emp();
            e[i].input(r,s,na);
            sc.nextLine();
        }
        for(int i =0;i<n;i++)
            e[i].display(); 
    }
}