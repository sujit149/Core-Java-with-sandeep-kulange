import java.util.Scanner;
class Employee {
//    String name;
//    int empId;
//    float salary;

    // making variable private and implementing class with that so as we make variable  private it will not be accessible outside class so implemetation will change
    private String name;
    private int empId;
    private float salary;

    void acceptRecord() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Name : ");
        name = sc.nextLine();
        System.out.println("EmpId : ");
        empId = sc.nextInt();
        System.out.println("salary: ");
        salary = sc.nextFloat();
    }

    void printRecord() {
    System.out.println("Name : "+ name);
    System.out.println("empId : "+ empId);
    System.out.println("salary: "+ salary);
    }
}

class Lecture3 {
    public static void main (String[] args) {
        // program to fetch values from command line
        // String name = args[0];
        // int empid = Integer.parseInt(args[1]);
        // float salary = Float.parseFloat(args[2]);

        // System.out.println("Name : " + name);
        // System.out.println("empid : "+ empid);
        // System.out.println("salary : "+ salary);

        


        // Program to take input from user

//        java.util.Scanner sc = new java.util.Scanner (System.in);
//        System.out.print("Please enter the name : ");
//        String name = sc.nextLine();
//
//         System.out.print("Please enter the empId : ");
//         int empId = sc.nextInt();
//
//         System.out.print("Please enter the salary : ");
//         float salary = sc.nextFloat();
//
//         System.out.println("Name is " + name);
//         System.out.println("emp id is" + empId);
//         System.out.println("Salary is" + salary);


        // code for OOPs concept class

//        Scanner sc = new Scanner(System.in);
//        Employee emp = new Employee();
//        System.out.println("Name :  ");
//        emp.name= sc.nextLine();
//
//        System.out.println("EmpId :  ");
//        emp.empId = sc.nextInt();
//
//        System.out.println("salary : ");
//        emp.salary = sc.nextFloat();
//
//        System.out.println(emp.name+ "  "+emp.empId+" "+emp.salary);


        // as we have made variable private in employee class it will not be available outside the class so new implemenattion is as below

        Employee emp = new Employee(); // instance creation
        emp.acceptRecord(); // message passing
        emp.printRecord();
    }
}