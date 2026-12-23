class Emp {
    int eno;
    String ename;

    public Emp() {
        this(1001, "ABC");
        System.out.println("From default constructor");
    }

    public Emp(int eno, String ename) {
        this(200000);
        System.out.println("Emp No : " + eno);
        System.out.println("Emp Name : " + ename);
    }
    public Emp(int sal) {
        
        System.out.println("Salary : " + sal);
    }
}
class Main6 {
    public static void main(String args[]) { // predefined static method
        Emp e = new Emp();
    }
}

