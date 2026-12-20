import java.util.Scanner;
class Employee {
    private String name;
    private int empId;
    private float salary;

    public String getName() {
        return name;
    }

    public int getEmpId() {
        return empId;
    }

    public float getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }
    public void setSalary(float salary) {
        this.salary = salary;
    }
}
public class Lecture42 {
  public static void main(String[] args) {
        Employee emp = new Employee();
       Scanner sc = new Scanner(System.in);
       System.out.println("Please enter the name");
      emp.setName(sc.nextLine());
       System.out.println("Please enter the employee Id");
      emp.setEmpId(sc.nextInt());
      System.out.println("Please enter the salary");
      emp.setSalary(sc.nextFloat());

      System.out.println(emp.getName()+ " " +emp.getEmpId()+ " " +emp.getSalary());
  }
}
