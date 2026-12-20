import java.util.Scanner;

class Lecture41 {
    public static void main (String[] args) {
        class Date {
            // fields get space inside instance
            int day;
            int month;
            int year;
        }

        // dt get space on stack(Method Local variable)
        // dt.day get space on heap(instance)
        Date dt = new Date(); // instance get space inside heap section
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter the day");
        dt.day = sc.nextInt();
        System.out.println("Please Enter the Month");
        dt.month = sc.nextInt();
        System.out.println("Please enter the Year");
        dt.year = sc.nextInt();

        System.out.println(dt.day+ "/" +dt.month+ "/" +dt.year );



    }
}