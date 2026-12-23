class Student{
    private String name;
    private int age;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
public class Main09{
  public static void main(String[] args){
    Student s = new Student();
    s.setName("kani");
    s.setAge(19);
    System.out.println("Name is : "+s.getName());
    System.out.println("Age is :"+s.getAge());
  }
}
